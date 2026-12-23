package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMimicube;

import java.util.List;

/** The mimicube model, ported from the mod's {@code ModelMimicube}. */
final class MimicubeModel extends MobModel<EntityMimicube> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-8.0f, -14.0f, -8.0f, 16.0f, 14.0f, 16.0f, 0, 0)),
            "innerbody", List.of(MobGeometry.box(-4.0f, -4.0f, -4.0f, 8.0f, 8.0f, 8.0f, 0, 31)),
            "mouth", List.of(MobGeometry.box(-2.0f, -2.0f, 0.0f, 2.0f, 2.0f, 1.0f, 0, 12)),
            "eye_left", List.of(MobGeometry.box(-1.5f, -1.5f, -1.0f, 3.0f, 3.0f, 2.0f, 0, 6)),
            "eye_right", List.of(MobGeometry.box(-1.5f, -1.5f, -1.0f, 3.0f, 3.0f, 2.0f, 0, 0))));

    final Part body;
    final Part innerbody;
    final Part mouth;
    final Part eye_left;
    final Part eye_right;

    MimicubeModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, 0.0f, 0.0f));
        innerbody = root.add(new Part("innerbody", 0.0f, -7.0f, 0.0f));
        mouth = innerbody.add(new Part("mouth", 2.0f, 4.0f, -5.0f));
        eye_left = innerbody.add(new Part("eye_left", 3.5f, -1.5f, -4.0f));
        eye_left.rotation(0.0f, 0.0f, 0.3054f);
        eye_right = innerbody.add(new Part("eye_right", -3.5f, -0.5f, -4.0f));
        eye_right.rotation(0.0f, 0.0f, -0.3927f);
        init(root);
    }

    @Override
    protected void setupAnim(EntityMimicube entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float idleSpeed = 0.1f;
        float idleDegree = 1.0f;
        bob(innerbody, idleDegree, idleSpeed, false, limbSwing, limbSwingAmount);
        flap(innerbody, idleSpeed * 1.3f, idleDegree * 0.05f, false, 2.0f, 0.0f, ageInTicks, 1.0f);
        float squish = entity.squishFactor;
        float squishScale = squish + 1.0f;
        innerbody.y += squish * -5.0f;
        body.setScale(1.0f, squishScale, 1.0f);
        if (entity.squishFactor == 0.0f) {
            body.setScale(1.0f, 1.0f, 1.0f);
        }
    }
}
