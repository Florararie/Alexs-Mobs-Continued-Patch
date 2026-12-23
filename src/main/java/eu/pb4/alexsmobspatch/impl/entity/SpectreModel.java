package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySpectre;
import net.minecraft.util.Mth;

import java.util.List;

/** The spectre model, ported from the mod's {@code ModelSpectre}. */
final class SpectreModel extends MobModel<EntitySpectre> {
    static final MobGeometry GEOMETRY = new MobGeometry(256, 256, MobGeometry.map(
            "body", List.of(MobGeometry.box(-12.0f, -5.5f, -12.0f, 24.0f, 6.0f, 24.0f, 43, 0)),
            "spine", List.of(MobGeometry.box(0.0f, -3.0f, -14.0f, 0.0f, 8.0f, 42.0f, 0, 0)),
            "tail", List.of(MobGeometry.box(0.0f, -6.0f, 0.0f, 0.0f, 11.0f, 27.0f, 76, 31)),
            "wing_left", List.of(MobGeometry.box(0.0f, -1.5f, 0.0f, 26.0f, 3.0f, 23.0f, 76, 76)),
            "wing_right", List.of(MobGeometry.box(-26.0f, -1.5f, 0.0f, 26.0f, 3.0f, 23.0f,
                    0, 51))));

    final Part body;
    final Part spine;
    final Part tail;
    final Part wing_left;
    final Part wing_right;

    SpectreModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -0.5f, 0.0f));
        body.rotation(0.0f, -0.7854f, 0.0f);
        spine = body.add(new Part("spine", 0.0f, -5.5f, 0.0f));
        spine.rotation(0.0f, 0.7854f, 0.0f);
        tail = spine.add(new Part("tail", 0.0f, 1.0f, 28.0f));
        var wingLeftPivot = body.add(new Part(null, 12.0f, -2.5f, -12.0f));
        wing_left = wingLeftPivot.add(new Part("wing_left", 0.0f, 0.0f, 0.0f));
        var wingRightPivot = body.add(new Part(null, -12.0f, -2.5f, 12.0f));
        wingRightPivot.rotation(0.0f, 1.5708f, 0.0f);
        wing_right = wingRightPivot.add(new Part("wing_right", 0.0f, 0.0f, 0.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntitySpectre entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float flySpeed = 0.2f;
        float flyDegree = 0.6f;
        swing(spine, flySpeed, flyDegree * 0.05f, false, 0.0f, 0.0f, ageInTicks, 1);
        swing(tail, flySpeed, flyDegree * 0.7f, true, 3.0f, 0.0f, ageInTicks, 1);
        flap(wing_left, flySpeed, flyDegree * 0.85f, true, 7.0f, 0.0f, ageInTicks, 1);
        flap(wing_right, flySpeed, flyDegree * 0.85f, false, 7.0f, 0.0f, ageInTicks, 1);
        walk(root, flySpeed, flyDegree * 0.15f, true, 7.3f, 0.0f, ageInTicks, 1);
        float partialTick = ageInTicks - entity.tickCount;
        float birdPitch = entity.prevBirdPitch
                + (entity.birdPitch - entity.prevBirdPitch) * partialTick;
        root.rotateX(birdPitch * Mth.DEG_TO_RAD);
    }
}
