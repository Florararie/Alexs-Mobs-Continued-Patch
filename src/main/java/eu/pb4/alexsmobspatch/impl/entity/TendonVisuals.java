package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTendonSegment;
import eu.pb4.alexsmobspatch.AlexsMobsPatch;
import eu.pb4.factorytools.api.virtualentity.ItemDisplayElementUtil;
import eu.pb4.polymer.virtualentity.api.ElementHolder;
import eu.pb4.polymer.virtualentity.api.attachment.IdentifiedUniqueEntityAttachment;
import eu.pb4.polymer.virtualentity.api.elements.ItemDisplayElement;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Display;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;

/**
 * Draws a tendon whip segment as the mod does: a curved chain of thin murmur-neck cubes stretching
 * from the segment before it to the claw, which trails behind as the whip extends.
 */
final class TendonVisuals extends ElementHolder {
    private static final int MAX_SEGMENTS = 128;
    private static final float MAX_EXTEND_TIME = EntityTendonSegment.MAX_EXTEND_TIME;
    /** ModelMurmurNeck.THIN scales the cube to three quarters of its width and depth. */
    private static final float THIN = 0.75f;

    private final EntityTendonSegment entity;
    private final List<ItemDisplayElement> chain = new ArrayList<>();
    private final ItemDisplayElement claw;

    TendonVisuals(EntityTendonSegment entity) {
        this.entity = entity;
        IdentifiedUniqueEntityAttachment.ofTicking(AlexsMobsPatch.id("tendon_segment_model"),
                this, entity);
        this.claw = ItemDisplayElementUtil.createSimple(stack(
                EntityVisuals.modelId("tendon_claw")));
        setup(this.claw);
        this.claw.setBillboardMode(Display.BillboardConstraints.CENTER);
    }

    private static ItemStack stack(net.minecraft.resources.Identifier model) {
        var stack = new ItemStack(Items.PAPER);
        stack.set(DataComponents.ITEM_MODEL, model);
        return stack;
    }

    private static void setup(ItemDisplayElement element) {
        element.setItemDisplayContext(ItemDisplayContext.FIXED);
        element.setInvisible(true);
        element.setViewRange(3.0f);
        element.setInterpolationDuration(1);
        element.setTeleportDuration(1);
    }

    private static ItemDisplayElement createChain() {
        var element = ItemDisplayElementUtil.createSimple(stack(
                EntityVisuals.mobPartModel("murmur_neck", "", "neck")));
        setup(element);
        return element;
    }

    private static double modifyVecAngle(double dimension) {
        double abs = Math.abs(dimension);
        return Math.signum(dimension) * Mth.clamp(Math.pow(abs, 0.1), 0.05 * abs, abs);
    }

    @Override
    protected void onTick() {
        this.tickChain();
        super.onTick();
    }

    private void tickChain() {
        Vec3 prior = EntityVisuals.tendonStart(this.entity);
        boolean showClaw = this.entity.hasClaw() || this.entity.isRetracting();
        if (prior == null) {
            for (var element : this.chain) {
                this.removeElement(element);
            }
            this.chain.clear();
            if (this.getElements().contains(this.claw)) {
                this.removeElement(this.claw);
            }
            return;
        }
        Vec3 current = this.entity.position();
        float progress = Mth.clamp(this.entity.getProgress() / MAX_EXTEND_TIME, 0.0f, 1.0f);
        // The renderer draws from the prior segment towards this one, with the claw at the end of
        // the portion that has extended so far.
        Vec3 to = prior.add(current.subtract(prior).scale(progress));
        int used = 0;
        Vec3 butt = prior;
        while (used < MAX_SEGMENTS && butt.distanceTo(to) > 1.0e-4) {
            double distance = Math.min(butt.distanceTo(to), 0.5);
            Vec3 linear = to.subtract(butt);
            Vec3 smoothed = new Vec3(modifyVecAngle(linear.x), modifyVecAngle(linear.y),
                    modifyVecAngle(linear.z));
            Vec3 next = smoothed.normalize().scale(distance).add(butt);
            this.renderNeck(used, butt, next);
            butt = next;
            used++;
        }
        for (int i = this.chain.size() - 1; i >= used; i--) {
            this.removeElement(this.chain.remove(i));
        }
        if (showClaw) {
            this.claw.setOverridePos(to);
            if (!this.getElements().contains(this.claw)) {
                this.addElement(this.claw);
                this.claw.setTeleportDuration(0);
            } else {
                this.claw.setTeleportDuration(1);
            }
            this.claw.setInterpolationDuration(1);
            this.claw.setTransformation(new Matrix4f());
            this.claw.startInterpolationIfDirty();
        } else if (this.getElements().contains(this.claw)) {
            this.removeElement(this.claw);
        }
    }

    private void renderNeck(int index, Vec3 from, Vec3 to) {
        while (this.chain.size() <= index) {
            this.chain.add(createChain());
        }
        var element = this.chain.get(index);
        boolean added = !this.getElements().contains(element);
        if (added) {
            this.addElement(element);
        }
        Vec3 sub = from.subtract(to);
        double horizontal = sub.horizontalDistance();
        float rotY = (float) (Math.atan2(sub.x, sub.z) * Mth.RAD_TO_DEG);
        float rotX = (float) (-(Math.atan2(sub.y, horizontal) * Mth.RAD_TO_DEG)) - 90.0f;
        float stretch = (float) sub.length();
        Matrix4f matrix = new Matrix4f();
        matrix.translate(0.0f, 12.0f / 16.0f, 0.0f);
        matrix.rotateY((float) Math.toRadians(rotY));
        matrix.rotateX((float) Math.toRadians(rotX));
        matrix.scale(THIN, stretch, THIN);
        element.setOverridePos(from);
        element.setTeleportDuration(added ? 0 : 1);
        element.setInterpolationDuration(1);
        element.setTransformation(matrix);
        element.startInterpolationIfDirty();
    }
}
