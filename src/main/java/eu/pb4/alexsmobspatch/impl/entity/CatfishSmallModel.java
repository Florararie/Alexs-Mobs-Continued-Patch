package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCatfish;

import java.util.List;

/** The small catfish model, ported from the mod's {@code ModelCatfishSmall}. */
final class CatfishSmallModel extends MobModel<EntityCatfish> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4.0f, -3.0f, -8.0f, 8.0f, 6.0f, 14.0f, 0, 0)),
            "left_barbel", List.of(MobGeometry.box(0.0f, 0.0f, 0.0f, 6.0f, 3.0f, 0.0f, 0, 10)),
            "right_barbel", List.of(MobGeometry.box(-6.0f, 0.0f, 0.0f, 6.0f, 3.0f, 0.0f, 0, 10, true)),
            "dorsal_fin", List.of(MobGeometry.box(0.0f, -4.0f, 0.0f, 0.0f, 4.0f, 5.0f, 0, 21)),
            "left_fin", List.of(MobGeometry.box(0.0f, 0.0f, -1.0f, 0.0f, 2.0f, 4.0f, 19, 21)),
            "right_fin", List.of(MobGeometry.box(0.0f, 0.0f, -1.0f, 0.0f, 2.0f, 4.0f, 19, 21, true)),
            "tail", List.of(
                    MobGeometry.box(-2.0f, -3.0f, -1.0f, 4.0f, 5.0f, 10.0f, 0, 21),
                    MobGeometry.box(0.0f, -4.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0, 0),
                    MobGeometry.box(0.0f, 2.0f, -1.0f, 0.0f, 2.0f, 6.0f, 0, 0)),
            "tail_fin", List.of(MobGeometry.box(0.0f, -7.0f, -2.0f, 0.0f, 9.0f, 10.0f, 19, 27))));

    final Part body;
    final Part left_barbel;
    final Part right_barbel;
    final Part dorsal_fin;
    final Part left_fin;
    final Part right_fin;
    final Part tail;
    final Part tail_fin;

    CatfishSmallModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -3.0f, 0.0f));
        left_barbel = body.add(new Part("left_barbel", 4.0f, 1.0f, -6.0f));
        left_barbel.rotation(0.0f, -0.6109f, 0.0f);
        right_barbel = body.add(new Part("right_barbel", -4.0f, 1.0f, -6.0f));
        right_barbel.rotation(0.0f, 0.6109f, 0.0f);
        dorsal_fin = body.add(new Part("dorsal_fin", 0.0f, -3.0f, -2.0f));
        dorsal_fin.rotation(-0.1309f, 0.0f, 0.0f);
        left_fin = body.add(new Part("left_fin", 4.0f, 2.0f, -3.0f));
        left_fin.rotation(0.0f, 0.0f, -0.9163f);
        right_fin = body.add(new Part("right_fin", -4.0f, 2.0f, -3.0f));
        right_fin.rotation(0.0f, 0.0f, 0.9163f);
        tail = body.add(new Part("tail", 0.0f, 0.0f, 7.0f));
        tail_fin = tail.add(new Part("tail_fin", 0.0f, 2.0f, 9.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityCatfish entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float idleSpeed = 0.2f;
        float idleDegree = 0.25f;
        float swimSpeed = 0.55f;
        float swimDegree = 0.75f;
        Part[] tailBoxes = {body, tail, tail_fin};
        chainSwing(tailBoxes, swimSpeed, swimDegree * 0.9f, -3, limbSwing, limbSwingAmount);
        flap(left_fin, swimSpeed, swimDegree, false, 4, -0.6f, limbSwing, limbSwingAmount);
        flap(right_fin, swimSpeed, swimDegree, true, 4, -0.6f, limbSwing, limbSwingAmount);
        walk(dorsal_fin, idleSpeed, idleDegree * 0.2f, true, 2, 0.1f, ageInTicks, 1);
        bob(body, idleSpeed, idleDegree, false, ageInTicks, 1);
        flap(left_fin, idleSpeed, idleDegree, false, 4, -0.1f, ageInTicks, 1);
        flap(right_fin, idleSpeed, idleDegree, true, 4, -0.1f, ageInTicks, 1);
        swing(left_barbel, idleSpeed, idleDegree, false, 2, 0.1f, ageInTicks, 1);
        swing(right_barbel, idleSpeed, idleDegree, true, 2, 0.1f, ageInTicks, 1);
        chainSwing(tailBoxes, idleSpeed, idleDegree * 0.1f, -2.5, ageInTicks, 1);
    }
}
