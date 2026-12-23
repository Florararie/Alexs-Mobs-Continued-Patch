package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityHammerheadShark;

import java.util.List;

/**
 * The mod's {@code ModelHammerheadShark} on the server: the same fifteen-part shark with the
 * tail chain, fins and head swing.
 */
final class HammerheadSharkModel extends MobModel<EntityHammerheadShark> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "main_body", List.of(MobGeometry.box(-5, -4, -14, 10, 10, 25, 0, 0)),
            "head", List.of(MobGeometry.box(-4, -1, -6.5f, 8, 7, 7, 40, 55)),
            "head_hammer", List.of(MobGeometry.box(-11, -1.5f, -3.5f, 22, 3, 7, 32, 36)),
            "finL", List.of(MobGeometry.box(-1, -1, -1, 14, 1, 6, 47, 47)),
            "finR", List.of(MobGeometry.box(-13, -1, -1, 14, 1, 6, 47, 47, true)),
            "topfin", List.of(MobGeometry.box(-1, -13, -2, 2, 14, 7, 0, 0)),
            "tail1", List.of(MobGeometry.box(-4, -2.5f, -0.75f, 8, 8, 15, 0, 36)),
            "tail_finL", List.of(MobGeometry.box(0, -1, 0, 8, 1, 4, 64, 55)),
            "tail_finR", List.of(MobGeometry.box(-8, -1, 0, 8, 1, 4, 64, 55, true)),
            "topfintail", List.of(MobGeometry.box(-0.5f, -4.0237f, -1.7836f, 1, 5, 4, 0, 36)),
            "tail2", List.of(MobGeometry.box(-2.5f, -2, -0.5f, 5, 6, 14, 46, 0)),
            "tailbottomend", List.of(MobGeometry.box(0, -11.5f, -2.5f, 1, 14, 6, 17, 60)),
            "tailtopend", List.of(MobGeometry.box(-1, -16.5f, -1.5f, 2, 19, 6, 0, 60))
    ));

    final Part main_body;
    final Part head;
    final Part head_hammer;
    final Part finL;
    final Part finR;
    final Part topfin;
    final Part tail1;
    final Part tail_finL;
    final Part tail_finR;
    final Part topfintail;
    final Part tail2;
    final Part tail3;
    final Part tailbottomend;
    final Part tailtopend;

    HammerheadSharkModel() {
        this.main_body = new Part("main_body", 0.0f, 18.0f, 0.0f);
        this.head = this.main_body.add(new Part("head", 0.0f, -1.0f, -14.5f));
        this.head_hammer = this.head.add(new Part("head_hammer", 0.0f, 1.5f, -7.0f));
        this.finL = this.main_body.add(new Part("finL", 6.0f, 6.0f, -6.5f))
                .rotation(0.0f, -0.2182f, 0.2618f);
        this.finR = this.main_body.add(new Part("finR", -6.0f, 6.0f, -6.5f))
                .rotation(0.0f, 0.2182f, -0.2618f);
        this.topfin = this.main_body.add(new Part("topfin", 0.0f, -4.0f, -3.5f))
                .rotation(-0.2182f, 0.0f, 0.0f);
        this.tail1 = this.main_body.add(new Part("tail1", 0.0f, -0.3f, 11.75f));
        this.tail_finL = this.tail1.add(new Part("tail_finL", 3.0f, 5.3f, 5.75f))
                .rotation(0.0f, -0.48f, 1.0036f);
        this.tail_finR = this.tail1.add(new Part("tail_finR", -3.0f, 5.3f, 5.75f))
                .rotation(0.0f, 0.48f, -1.0036f);
        this.topfintail = this.tail1.add(new Part("topfintail", 0.0f, -2.7f, 9.75f))
                .rotation(-0.2182f, 0.0f, 0.0f);
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, 0.3f, 14.75f));
        this.tail3 = this.tail2.add(new Part("tail3", 0.0f, 0.0f, 12.0f));
        this.tailbottomend = this.tail3.add(new Part("tailbottomend", -0.5f, 1.5f, 0.0f))
                .rotation(-2.7489f, 0.0f, 0.0f);
        this.tailtopend = this.tail3.add(new Part("tailtopend", 0.0f, -0.5f, 0.0f))
                .rotation(-0.829f, 0.0f, 0.0f);
        this.init(this.main_body);
    }

    void setupAnim(EntityHammerheadShark entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        Part[] tailBoxes = new Part[]{this.main_body, this.tail1, this.tail2, this.tail3};
        float swimSpeed = 0.4f;
        float swimDegree = 0.5f;
        this.chainSwing(tailBoxes, swimSpeed, swimDegree * 0.9f, -2, limbSwing, limbSwingAmount);
        this.bob(this.main_body, swimSpeed * 0.5f, swimDegree * 5f, false, limbSwing, limbSwingAmount);
        this.walk(this.topfin, swimSpeed, swimDegree * 0.1f, true, 1f, 0.2f, limbSwing, limbSwingAmount);
        this.walk(this.tail_finL, swimSpeed, swimDegree * 0.2f, true, 2f, 0.2f, limbSwing, limbSwingAmount);
        this.walk(this.tail_finR, swimSpeed, swimDegree * 0.2f, true, 2f, 0.2f, limbSwing, limbSwingAmount);
        this.flap(this.finL, swimSpeed, swimDegree * 0.6f, false, 1f, 0.1f, limbSwing, limbSwingAmount);
        this.flap(this.finR, swimSpeed, swimDegree * 0.6f, true, 1f, 0.1f, limbSwing, limbSwingAmount);
        this.swing(this.tail_finL, swimSpeed, swimDegree * 0.1f, false, 3f, -0.1f, limbSwing, limbSwingAmount);
        this.swing(this.tail_finR, swimSpeed, swimDegree * 0.1f, true, 3f, -0.1f, limbSwing, limbSwingAmount);
        this.swing(this.head, swimSpeed, swimDegree * 0.2f, true, 2f, 0f, limbSwing, limbSwingAmount);
    }
}
