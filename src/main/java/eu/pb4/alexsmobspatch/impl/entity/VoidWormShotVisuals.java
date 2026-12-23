package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityVoidWormShot;
import eu.pb4.alexsmobspatch.AlexsMobsPatch;
import eu.pb4.factorytools.api.virtualentity.ItemDisplayElementUtil;
import eu.pb4.polymer.virtualentity.api.ElementHolder;
import eu.pb4.polymer.virtualentity.api.attachment.IdentifiedUniqueEntityAttachment;
import eu.pb4.polymer.virtualentity.api.elements.ItemDisplayElement;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Brightness;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Draws the void worm's shot with its two spinning cubes, matching RenderVoidWormShot and
 * ModelVoidWormShot's scaling and rotation, plus the red-to-white homing tint.
 */
final class VoidWormShotVisuals extends ElementHolder {
    private final EntityVoidWormShot entity;
    private final ItemDisplayElement outer;
    private final ItemDisplayElement inner;
    private int lastTint = -1;

    VoidWormShotVisuals(EntityVoidWormShot entity) {
        this.entity = entity;
        IdentifiedUniqueEntityAttachment.ofTicking(AlexsMobsPatch.id("void_worm_shot_model"),
                this, entity);
        this.outer = create(EntityVisuals.modelId("void_worm_shot"));
        this.inner = create(EntityVisuals.modelId("void_worm_shot_inner"));
        this.addElement(this.outer);
        this.addElement(this.inner);
    }

    private static ItemDisplayElement create(Identifier modelId) {
        var stack = new ItemStack(Items.PAPER);
        stack.set(DataComponents.ITEM_MODEL, modelId);
        var element = ItemDisplayElementUtil.createSimple(stack);
        element.setItemDisplayContext(ItemDisplayContext.FIXED);
        element.setInvisible(true);
        element.setViewRange(3.0f);
        element.setBrightness(Brightness.FULL_BRIGHT);
        element.setOffset(Vec3.ZERO);
        element.setDisplaySize(3.0f, 3.0f);
        element.setTeleportDuration(3);
        element.setInterpolationDuration(3);
        return element;
    }

    @Override
    protected void onTick() {
        float ageInTicks = this.entity.tickCount + 1.0f;
        float home = (this.entity.prevStopHomingProgress
                + (this.entity.getStopHomingProgress() - this.entity.prevStopHomingProgress))
                / EntityVoidWormShot.HOME_FOR;
        float tint = Math.max(Math.min(home, 1.0f), 0.2f);
        int color = 0xFF000000 | ((int) (tint * 255.0f) << 16)
                | ((int) (tint * 255.0f) << 8) | 255;
        if (color != this.lastTint) {
            this.lastTint = color;
            var stack = new ItemStack(Items.PAPER);
            stack.set(DataComponents.ITEM_MODEL, EntityVisuals.modelId("void_worm_shot"));
            stack.set(DataComponents.DYED_COLOR, new DyedItemColor(color & 0xFFFFFF));
            this.outer.setItem(stack);
            var innerStack = new ItemStack(Items.PAPER);
            innerStack.set(DataComponents.ITEM_MODEL,
                    EntityVisuals.modelId("void_worm_shot_inner"));
            innerStack.set(DataComponents.DYED_COLOR, new DyedItemColor(color & 0xFFFFFF));
            this.inner.setItem(innerStack);
        }
        var base = new Matrix4f()
                .rotateX((float) Math.PI)
                .rotateY((float) Math.toRadians(this.entity.getYRot()))
                .rotateX((float) Math.toRadians(this.entity.getXRot()))
                .translate(0.0f, -0.3125f, 0.0f);
        float outerScale = 1.0f + 0.5f * Math.abs((float) Math.cos(ageInTicks * 0.2f));
        var outerMatrix = new Matrix4f(base)
                .rotateX(ageInTicks * 0.5f)
                .scale(outerScale, outerScale, outerScale);
        this.outer.setTransformation(outerMatrix);
        this.outer.startInterpolationIfDirty();
        float innerScale = 1.0f + 0.25f * Math.abs((float) Math.sin(ageInTicks * 0.6f));
        var innerMatrix = new Matrix4f(base)
                .rotateX(ageInTicks * 0.25f)
                .scale(innerScale, innerScale, innerScale);
        this.inner.setTransformation(innerMatrix);
        this.inner.startInterpolationIfDirty();
        super.onTick();
    }
}
