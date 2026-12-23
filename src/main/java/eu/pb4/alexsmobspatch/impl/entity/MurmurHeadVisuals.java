package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMurmurHead;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

import java.util.ArrayList;
import java.util.List;

/** Draws the murmur head and the curved neck chain that joins it to the body. */
final class MurmurHeadVisuals extends MobVisuals<EntityMurmurHead, MurmurHeadModel> {
    static final MobGeometry NECK_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "neck", List.of(
                    MobGeometry.box(-2.0f, 0.0f, -2.0f, 4.0f, 16.0f, 4.0f, 0, 60))));

    private static final int MAX_NECK_SEGMENTS = 128;
    private final List<eu.pb4.polymer.virtualentity.api.elements.ItemDisplayElement> neck =
            new ArrayList<>();
    private String neckVariant = "";

    MurmurHeadVisuals(EntityMurmurHead entity) {
        super(entity, new MurmurHeadModel(), MurmurHeadModel.GEOMETRY, MurmurBodyVisuals.TEXTURES,
                "murmur_head", 0.85f, 1.0f, 0.0f, 0.0f, 0.3f);
    }

    @Override
    protected void setupAnim(MurmurHeadModel model, EntityMurmurHead entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityMurmurHead entity) {
        return entity.isAngry() ? "angry" : "";
    }

    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        var entity = this.entity;
        float bodyYaw = eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction
                .getBodyYaw(entity);
        if (entity.isFullyFrozen()) {
            bodyYaw += (float) (Math.cos(entity.tickCount * 3.25) * Math.PI * 0.4f);
        }
        stack.scale(entity.getScale());
        if (!entity.hasPose(Pose.SLEEPING)) {
            stack.rotateY((float) Math.toRadians(180.0f - bodyYaw));
        }
        if (entity.deathTime > 0) {
            // The murmur head's flip degrees are zero.
        } else if (entity.isAutoSpinAttack()) {
            stack.rotateX((float) Math.toRadians(-90.0f - entity.getXRot()));
            stack.rotateY((float) Math.toRadians(entity.tickCount * -75.0f));
        } else if (entity.hasCustomName()) {
            String name = ChatFormatting.stripFormatting(entity.getName().getString());
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, entity.getBbHeight() + 0.1f, 0.0f);
                stack.rotateZ((float) Math.toRadians(180.0f));
            }
        }
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    @Override
    protected int teleportDuration() {
        return 1;
    }

    @Override
    protected int interpolationDuration() {
        return 1;
    }

    @Override
    protected void onTick() {
        // The neck must be laid out before the holder moves its elements, otherwise its
        // override positions are shifted a tick ahead of the head.
        this.updateNeck();
        super.onTick();
    }

    private static ItemStack neckStack(String variant) {
        var stack = new ItemStack(Items.PAPER);
        stack.set(DataComponents.ITEM_MODEL,
                EntityVisuals.mobPartModel("murmur_neck", variant, "neck"));
        return stack;
    }

    private static double modifyVecAngle(double dimension) {
        double abs = Math.abs(dimension);
        return Math.signum(dimension) * Mth.clamp(Math.pow(abs, 0.1), 0.01 * abs, abs);
    }

    /** Builds the same smoothed chain as RenderMurmurHead#render and places one display per link. */
    private void updateNeck() {
        var entity = this.entity;
        boolean show = this.visible(entity);
        if (!show) {
            for (var element : this.neck) {
                hide(element);
            }
            return;
        }
        float partialTick = 1.0f;
        Vec3 renderingAt = new Vec3(
                Mth.lerp(partialTick, entity.xo, entity.getX()),
                Mth.lerp(partialTick, entity.yo, entity.getY()),
                Mth.lerp(partialTick, entity.zo, entity.getZ()));
        Vec3 top = entity.getNeckTop(partialTick).subtract(renderingAt);
        Vec3 bottom = entity.getNeckBottom(partialTick).subtract(renderingAt);
        Vec3 moveDownFrom = bottom.subtract(top);
        Vec3 moveUpTowards = top.subtract(bottom);
        Vec3 origin = renderingAt.add(moveDownFrom.x, moveDownFrom.y - 0.5f, moveDownFrom.z);
        float headYaw = Mth.rotLerp(partialTick, entity.yBodyRotO, entity.yBodyRot);
        String variant = this.variantOf(entity);
        if (!variant.equals(this.neckVariant)) {
            this.neckVariant = variant;
            if (!this.neck.isEmpty()) {
                ItemStack stack = neckStack(variant);
                for (var element : this.neck) {
                    element.setItem(stack.copy());
                }
            }
        }

        int used = 0;
        Vec3 current = Vec3.ZERO;
        while (used < MAX_NECK_SEGMENTS && current.distanceTo(moveUpTowards) > 0.2) {
            double remainingDistance = Math.min(current.distanceTo(moveUpTowards), 1.0);
            Vec3 linearVec = moveUpTowards.subtract(current);
            Vec3 powVec = new Vec3(modifyVecAngle(linearVec.x), modifyVecAngle(linearVec.y),
                    modifyVecAngle(linearVec.z));
            Vec3 smoothedVec = remainingDistance < 1.0 ? linearVec : powVec;
            Vec3 next = smoothedVec.normalize().scale(remainingDistance).add(current);
            this.renderNeckCube(used, origin.add(current), origin.add(next), headYaw);
            current = next;
            used++;
        }
        for (int i = used; i < this.neck.size(); i++) {
            hide(this.neck.get(i));
        }
        for (int i = this.neck.size() - 1; i >= used; i--) {
            this.neck.remove(i);
        }
    }

    private void renderNeckCube(int index, Vec3 from, Vec3 to, float additionalYaw) {
        while (this.neck.size() <= index) {
            var element = createElement(EntityVisuals.mobPartModel("murmur_neck",
                    this.neckVariant, "neck"));
            element.setItem(neckStack(this.neckVariant));
            this.neck.add(element);
        }
        Vec3 sub = from.subtract(to);
        double d = sub.horizontalDistance();
        float rotY = (float) (Math.atan2(sub.x, sub.z) * Mth.RAD_TO_DEG);
        float rotX = (float) (-(Math.atan2(sub.y, d) * Mth.RAD_TO_DEG)) - 90.0f;
        float stretch = (float) sub.length();
        Matrix4f matrix = new Matrix4f();
        matrix.translate(0.0f, 12.0f / 16.0f, 0.0f);
        matrix.rotateY((float) Math.toRadians(rotY));
        matrix.rotateX((float) Math.toRadians(rotX));
        matrix.rotateY((float) Math.toRadians(-additionalYaw));
        matrix.scale(1.0f, stretch, 1.0f);
        var element = this.neck.get(index);
        element.setOverridePos(from);
        updateElement(element, matrix);
    }
}
