package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBlobfish;

import java.util.List;

/** The depressurised blobfish model, ported from the mod's {@code ModelBlobfishDepressurized}. */
final class BlobfishDepressurizedModel extends MobModel<EntityBlobfish> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4.0f, -3.5f, -9.0f, 8.0f, 6.0f, 9.0f, 0, 0)),
            "nose", List.of(MobGeometry.box(-1.5f, -1.0f, -1.0f, 3.0f, 2.0f, 1.0f, 0, 0)),
            "tail", List.of(MobGeometry.box(-3.0f, -3.25f, 0.0f, 6.0f, 5.0f, 4.0f, 0, 16)),
            "tail_fin", List.of(MobGeometry.box(0.0f, -3.0f, 0.0f, 0.0f, 5.0f, 5.0f, 16, 21)),
            "fin_left", List.of(MobGeometry.box(0.0f, -1.5f, 0.0f, 3.0f, 3.0f, 0.0f, 0, 4)),
            "fin_right", List.of(MobGeometry.box(-3.0f, -1.5f, 0.0f, 3.0f, 3.0f, 0.0f, 0, 4, true))));

    final Part body;
    final Part nose;
    final Part tail;
    final Part tail_fin;
    final Part fin_left;
    final Part fin_right;

    BlobfishDepressurizedModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -2.5f, 1.0f));
        nose = body.add(new Part("nose", 0.0f, -0.5f, -9.0f));
        tail = body.add(new Part("tail", 0.0f, 0.75f, 0.0f));
        tail_fin = tail.add(new Part("tail_fin", 0.0f, -0.25f, 4.0f));
        fin_left = body.add(new Part("fin_left", 4.0f, 2.0f, -4.0f));
        fin_left.rotation(-1.5708f, 0.0f, 0.0f);
        fin_right = body.add(new Part("fin_right", -4.0f, 2.0f, -4.0f));
        fin_right.rotation(-1.5708f, 0.0f, 0.0f);
        init(root);
    }

    @Override
    protected void setupAnim(EntityBlobfish entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        if (!entity.onGround()) {
            body.xRot = headPitch * (float) Math.PI / 180.0f;
        }
        float swimSpeed = 1.5f;
        float swimDegree = 0.85f;
        swing(tail, swimSpeed, swimDegree * 0.5f, false, 0, 0, limbSwing, limbSwingAmount);
        swing(tail_fin, swimSpeed, swimDegree * 0.5f, false, 0, 0, limbSwing, limbSwingAmount);
        flap(fin_left, swimSpeed, swimDegree, false, 3.0f, -0.3f, limbSwing, limbSwingAmount);
        flap(fin_right, swimSpeed, swimDegree, true, 3.0f, -0.3f, limbSwing, limbSwingAmount);
        float squish = entity.squishFactor;
        float f1 = 1.0f / (squish + 1.0f);
        float squishScale = 1.0f / f1;
        body.setScale(1.0f, squishScale, 1.0f);
        body.y += squish * -5.0f;
        body.setShouldScaleChildren(true);
    }
}
