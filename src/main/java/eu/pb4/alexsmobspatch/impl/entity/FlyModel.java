package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFly;

import java.util.List;

/**
 * The mod's {@code ModelFly} on the server: the same six-part model, resting wing pose and flight
 * flutter.
 */
final class FlyModel extends MobModel<EntityFly> {
    static final MobGeometry GEOMETRY = new MobGeometry(32, 32, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2, -2, -3, 4, 4, 6, 0, 0)),
            "legs", List.of(MobGeometry.box(-1.5f, 0, 0, 3, 1, 5, 0, 11)),
            "left_wing", List.of(MobGeometry.box(0, 0, -1, 4, 0, 3, 12, 11)),
            "right_wing", List.of(MobGeometry.box(-4, 0, -1, 4, 0, 3, 12, 11, true)),
            "mouth", List.of(MobGeometry.box(0, 0, -1, 0, 4, 2, 15, 16))
    ));

    final Part body;
    final Part legs;
    final Part left_wing;
    final Part right_wing;
    final Part mouth;

    FlyModel() {
        this.body = new Part("body", 0.0f, 21.0f, 0.0f);
        this.legs = this.body.add(new Part("legs", 0.0f, 2.0f, -2.0f));
        this.left_wing = this.body.add(new Part("left_wing", 1.0f, -2.0f, -1.0f));
        this.right_wing = this.body.add(new Part("right_wing", -1.0f, -2.0f, -1.0f));
        this.mouth = this.body.add(new Part("mouth", 0.0f, 0.0f, -3.0f));
        this.init(this.body);
    }

    void setupAnim(EntityFly entity, float limbSwing, float limbSwingAmount, float ageInTicks) {
        this.resetToDefaultPose();
        float flySpeed = 1.4f;
        float flyDegree = 0.8f;
        float idleSpeed = 1.4f;
        float idleDegree = 0.8f;
        this.walk(this.mouth, idleSpeed * 0.2f, idleDegree * 0.1f, false, -1, 0.2f,
                ageInTicks, 1);
        this.flap(this.mouth, idleSpeed * 0.2f, idleDegree * 0.05f, false, -2, 0f,
                ageInTicks, 1);
        boolean resting = entity.onGround() && entity.getDeltaMovement().lengthSqr() < 1.0e-7;
        if (resting) {
            this.left_wing.rotateZ(rad(-35));
            this.right_wing.rotateZ(rad(35));
            this.swing(this.legs, flySpeed * 0.6f, flyDegree * 0.2f, false, 1, 0f,
                    limbSwing, limbSwingAmount);
        } else {
            this.flap(this.left_wing, flySpeed * 1.3f, flyDegree, true, 0, 0.2f, ageInTicks, 1);
            this.flap(this.right_wing, flySpeed * 1.3f, flyDegree, false, 0, 0.2f, ageInTicks, 1);
            this.walk(this.legs, flySpeed * 0.2f, flyDegree * 0.2f, false, 1, 0.2f,
                    ageInTicks, 1);
        }
    }
}
