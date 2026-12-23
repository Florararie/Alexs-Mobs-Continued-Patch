package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRoadrunner;

import java.util.List;

/**
 * The mod's {@code ModelRoadrunner} on the server: the same part tree, rest rotations and pose
 * code, including the meep's spinning-leg pose and wing flap.
 */
final class RoadrunnerModel extends MobModel<EntityRoadrunner> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2, -2, -3, 4, 4, 7, 23, 14)),
            "left_wing", List.of(MobGeometry.box(0, 0, 0, 0, 4, 11, 0, 14)),
            "right_wing", List.of(MobGeometry.box(0, 0, 0, 0, 4, 11, 0, 14, true)),
            "tail", List.of(MobGeometry.box(-4, 0, 0, 8, 0, 13, 0, 0)),
            "neck", List.of(
                    MobGeometry.box(-1.5f, -6, -1.3f, 3, 8, 3, 0, 0),
                    MobGeometry.box(0, -8, -1.3f, 0, 4, 5, 0, 14)),
            "beak", List.of(
                    MobGeometry.box(-0.5f, -0.5f, -4.2f, 1, 1, 4, 12, 14),
                    MobGeometry.box(-1, -0.1f, -2.1f, 2, 1, 2, 47, 22)),
            "right_spin", List.of(MobGeometry.box(-1, -2.5f, -2.5f, 2, 5, 5, 42, 9, true)),
            "left_spin", List.of(MobGeometry.box(-1, -2.5f, -2.5f, 2, 5, 5, 42, 9)),
            "left_leg", List.of(MobGeometry.box(-0.5f, 0, 0, 1, 2, 0, 0, 0)),
            "left_knee", List.of(MobGeometry.box(-0.5f, 0, 0, 1, 4, 0, 0, 14)),
            "left_foot", List.of(MobGeometry.box(-1.5f, -2.5f, 0, 3, 5, 0, 23, 14)),
            "right_leg", List.of(MobGeometry.box(-0.5f, 0, 0, 1, 2, 0, 0, 0, true)),
            "right_knee", List.of(MobGeometry.box(-0.5f, 0, 0, 1, 4, 0, 0, 14, true)),
            "right_foot", List.of(MobGeometry.box(-1.5f, -2.5f, 0, 3, 5, 0, 23, 14, true))
    ));

    final Part root;
    final Part body;
    final Part left_wing;
    final Part right_wing;
    final Part tail;
    final Part neck;
    final Part beak;
    final Part right_spin;
    final Part left_spin;
    final Part left_leg;
    final Part left_knee;
    final Part left_foot;
    final Part right_leg;
    final Part right_knee;
    final Part right_foot;

    RoadrunnerModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -7.0f, 0.0f));
        this.left_wing = this.body.add(new Part("left_wing", 2.0f, -1.0f, -3.0f)
                .rotation(-0.0873f, 0.1309f, -0.1745f));
        this.right_wing = this.body.add(new Part("right_wing", -2.0f, -1.0f, -3.0f)
                .rotation(-0.0873f, -0.1309f, 0.1745f));
        this.tail = this.body.add(new Part("tail", 0.0f, -1.6f, 4.0f)
                .rotation(0.6545f, 0.0f, 0.0f));
        this.neck = this.body.add(new Part("neck", 0.0f, -0.7f, -2.9f)
                .rotation(0.6545f, 0.0f, 0.0f));
        this.beak = this.neck.add(new Part("beak", 0.0f, -4.5f, -0.8f)
                .rotation(-0.3491f, 0.0f, 0.0f));
        this.right_spin = this.body.add(new Part("right_spin", -1.5f, 4.5f, 1.5f)
                .rotation(0.5236f, 0.0f, 0.0f));
        this.left_spin = this.body.add(new Part("left_spin", 1.5f, 4.5f, 1.5f)
                .rotation(0.5236f, 0.0f, 0.0f));
        this.left_leg = this.body.add(new Part("left_leg", 1.5f, 2.0f, 3.0f)
                .rotation(0.5672f, 0.0f, 0.0f));
        this.left_knee = this.left_leg.add(new Part("left_knee", 0.0f, 2.0f, 0.0f)
                .rotation(-1.1781f, 0.0f, 0.0f));
        this.left_foot = this.left_knee.add(new Part("left_foot", 0.0f, 4.0f, 0.0f)
                .rotation(-0.9599f, 0.0f, 0.0f));
        this.right_leg = this.body.add(new Part("right_leg", -1.5f, 2.0f, 3.0f)
                .rotation(0.5672f, 0.0f, 0.0f));
        this.right_knee = this.right_leg.add(new Part("right_knee", 0.0f, 2.0f, 0.0f)
                .rotation(-1.1781f, 0.0f, 0.0f));
        this.right_foot = this.right_knee.add(new Part("right_foot", 0.0f, 4.0f, 0.0f)
                .rotation(-0.9599f, 0.0f, 0.0f));
        this.init(this.root);
    }

    void setupAnim(EntityRoadrunner entityIn, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float walkSpeed = 0.9f;
        float walkDegree = 0.4f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.4f;
        float runProgress = 5f * limbSwingAmount;
        boolean spinnyLegs = limbSwingAmount > 0.5f && entityIn.isMeep();
        float biteProgress = entityIn.attackProgress;
        this.progressRotationPrev(this.neck, biteProgress, rad(55), 0, 0, 5f);
        this.progressRotationPrev(this.body, runProgress, rad(-5), 0, 0, 5f);
        this.progressRotationPrev(this.neck, runProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.right_leg, runProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, runProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.tail, runProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.right_wing, runProgress, rad(-10), rad(-30), rad(40), 5f);
        this.progressRotationPrev(this.left_wing, runProgress, rad(-10), rad(30), rad(-40), 5f);
        this.swing(this.tail, idleSpeed, idleDegree, false, 0f, 0f, ageInTicks, 1);
        this.walk(this.neck, idleSpeed, idleDegree * 0.2f, false, 0f, -0.1f, ageInTicks, 1);
        this.walk(this.right_leg, walkSpeed, walkDegree * 1.2f, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_leg, walkSpeed, walkDegree * 1.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_knee, walkSpeed, walkDegree * 0.5f, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_knee, walkSpeed, walkDegree * 0.5f, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.flap(this.left_wing, walkSpeed, walkDegree, true, 2f, 0.1f, limbSwing, limbSwingAmount);
        this.flap(this.right_wing, walkSpeed, walkDegree, false, 2f, 0.1f, limbSwing, limbSwingAmount);
        this.left_foot.xRot = -(this.left_leg.xRot + this.left_knee.xRot + this.body.xRot)
                - (float) (Math.PI / 2.0);
        this.right_foot.xRot = -(this.right_leg.xRot + this.right_knee.xRot + this.body.xRot)
                - (float) (Math.PI / 2.0);
        this.left_leg.y += 1.5f * (float) (Math.sin((double) (limbSwing * walkSpeed) + 2)
                * (double) limbSwingAmount * (double) walkDegree
                - (double) (limbSwingAmount * walkDegree));
        this.right_leg.y += 1.5f * (float) (Math.sin(-(double) (limbSwing * walkSpeed) - 2)
                * (double) limbSwingAmount * (double) walkDegree
                - (double) (limbSwingAmount * walkDegree));
        float f = entityIn.wingRotation;
        float f1 = entityIn.destPos;
        float wingSwing = (net.minecraft.util.Mth.sin(f) + 1.0f) * f1;
        this.flap(this.left_wing, 0.95f, 0.9f, true, 0f, 0.2f, wingSwing, wingSwing > 0 ? 1 : 0);
        this.flap(this.right_wing, 0.95f, 0.9f, false, 0f, 0.2f, wingSwing, wingSwing > 0 ? 1 : 0);
        this.faceTarget(netHeadYaw, headPitch, 1, this.neck);
        if (spinnyLegs) {
            this.right_spin.showModel = true;
            this.left_spin.showModel = true;
            this.right_leg.showModel = false;
            this.left_leg.showModel = false;
            float wobbleXZ = 1f + (1f + (float) Math.sin(ageInTicks * 0.6f - 3f)) * 0.6f;
            float wobbleY = 1f + (1f + (float) Math.sin(ageInTicks * 0.6f - 2f)) * 0.6f;
            this.right_spin.setScale(1, wobbleY, wobbleXZ);
            this.left_spin.setScale(1, wobbleY, wobbleXZ);
            this.right_spin.rotateX(limbSwingAmount * ageInTicks * 2);
            this.left_spin.rotateX(limbSwingAmount * ageInTicks * 2);
            this.bob(this.body, walkSpeed, walkDegree * 5f, true, limbSwing, limbSwingAmount);
        } else {
            this.right_spin.showModel = false;
            this.left_spin.showModel = false;
            this.right_leg.showModel = true;
            this.left_leg.showModel = true;
            this.walk(this.tail, walkSpeed, walkDegree, false, 2f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.neck, walkSpeed, walkDegree * 0.7f, false, 1f, -0.2f, limbSwing, limbSwingAmount);
            this.bob(this.body, walkSpeed * 2f, walkDegree * 2f, false, limbSwing, limbSwingAmount);
        }
    }
}
