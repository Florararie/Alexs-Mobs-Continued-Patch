package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCatfish;

import java.util.List;

/** The medium catfish model, ported from the mod's {@code ModelCatfishMedium}. */
final class CatfishMediumModel extends MobModel<EntityCatfish> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-7.0f, -6.0f, -10.0f, 14.0f, 11.0f, 18.0f, 0, 0)),
            "dorsal_fin", List.of(MobGeometry.box(0.0f, -4.0f, -1.0f, 0.0f, 4.0f, 7.0f, 0, 0)),
            "left_fin", List.of(MobGeometry.box(0.0f, 0.0f, -1.0f, 0.0f, 3.0f, 5.0f, 0, 30)),
            "right_fin", List.of(MobGeometry.box(0.0f, 0.0f, -1.0f, 0.0f, 3.0f, 5.0f, 0, 30, true)),
            "tail", List.of(
                    MobGeometry.box(-5.0f, -4.0f, -1.0f, 10.0f, 8.0f, 19.0f, 0, 30),
                    MobGeometry.box(0.0f, 4.0f, 1.0f, 0.0f, 4.0f, 12.0f, 53, 18),
                    MobGeometry.box(0.0f, -6.0f, 4.0f, 0.0f, 2.0f, 4.0f, 8, 0)),
            "tail_fin", List.of(MobGeometry.box(0.0f, -3.0f, -6.0f, 0.0f, 13.0f, 21.0f, 38, 37)),
            "head", List.of(MobGeometry.box(-6.0f, -5.0f, -5.0f, 12.0f, 9.0f, 6.0f, 47, 0)),
            "left_BigWhisker", List.of(MobGeometry.box(0.0f, 0.0f, 0.0f, 8.0f, 5.0f, 0.0f, 0, 12)),
            "right_BigWhisker", List.of(MobGeometry.box(-8.0f, 0.0f, 0.0f, 8.0f, 5.0f, 0.0f, 0, 12, true)),
            "left_SmallWhisker", List.of(MobGeometry.box(0.0f, 0.0f, 0.0f, 5.0f, 3.0f, 0.0f, 6, 30)),
            "right_SmallWhisker", List.of(MobGeometry.box(-5.0f, 0.0f, 0.0f, 5.0f, 3.0f, 0.0f, 6, 30, true))));

    final Part body;
    final Part dorsal_fin;
    final Part left_fin;
    final Part right_fin;
    final Part tail;
    final Part tail_fin;
    final Part head;
    final Part left_BigWhisker;
    final Part right_BigWhisker;
    final Part left_SmallWhisker;
    final Part right_SmallWhisker;

    CatfishMediumModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -5.0f, 0.0f));
        dorsal_fin = body.add(new Part("dorsal_fin", 0.0f, -6.0f, 0.0f));
        left_fin = body.add(new Part("left_fin", 7.0f, 3.0f, -2.0f));
        left_fin.rotation(0.0f, 0.0f, -0.7854f);
        right_fin = body.add(new Part("right_fin", -7.0f, 3.0f, -2.0f));
        right_fin.rotation(0.0f, 0.0f, 0.7854f);
        tail = body.add(new Part("tail", 0.0f, -2.0f, 9.0f));
        tail_fin = tail.add(new Part("tail_fin", 0.0f, -4.0f, 17.0f));
        head = body.add(new Part("head", 0.0f, -1.0f, -11.0f));
        left_BigWhisker = head.add(new Part("left_BigWhisker", 6.0f, 1.0f, -2.0f));
        left_BigWhisker.rotation(0.0f, -0.5236f, 0.0f);
        right_BigWhisker = head.add(new Part("right_BigWhisker", -6.0f, 1.0f, -2.0f));
        right_BigWhisker.rotation(0.0f, 0.5236f, 0.0f);
        left_SmallWhisker = head.add(new Part("left_SmallWhisker", 6.0f, 3.0f, -2.0f));
        left_SmallWhisker.rotation(0.0f, 0.0f, 0.4363f);
        right_SmallWhisker = head.add(new Part("right_SmallWhisker", -6.0f, 3.0f, -2.0f));
        right_SmallWhisker.rotation(0.0f, 0.0f, -0.4363f);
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
        chainSwing(tailBoxes, swimSpeed, swimDegree * 0.9f, -2.5, limbSwing, limbSwingAmount);
        swing(head, swimSpeed, swimDegree * 0.2f, true, 2.0f, 0, limbSwing, limbSwingAmount);
        flap(left_fin, swimSpeed, swimDegree, false, 4, -0.6f, limbSwing, limbSwingAmount);
        flap(right_fin, swimSpeed, swimDegree, true, 4, -0.6f, limbSwing, limbSwingAmount);
        bob(body, idleSpeed, idleDegree, false, ageInTicks, 1);
        flap(left_fin, idleSpeed, idleDegree, false, 4, -0.1f, ageInTicks, 1);
        flap(right_fin, idleSpeed, idleDegree, true, 4, -0.1f, ageInTicks, 1);
        swing(left_BigWhisker, idleSpeed, idleDegree, false, 2, 0.1f, ageInTicks, 1);
        swing(right_BigWhisker, idleSpeed, idleDegree, true, 2, 0.1f, ageInTicks, 1);
        swing(left_SmallWhisker, idleSpeed, idleDegree, false, 3, 0.1f, ageInTicks, 1);
        swing(right_SmallWhisker, idleSpeed, idleDegree, true, 3, 0.1f, ageInTicks, 1);
        chainSwing(tailBoxes, idleSpeed, idleDegree * 0.1f, -2.5, ageInTicks, 1);
    }
}
