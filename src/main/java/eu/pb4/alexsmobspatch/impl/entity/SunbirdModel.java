package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySunbird;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelSunbird} on the server: the same part tree, wing flaps and tail motion,
 * and the body pitch the entity steers with.
 */
final class SunbirdModel extends MobModel<EntitySunbird> {
    static final MobGeometry GEOMETRY = new MobGeometry(256, 256, MobGeometry.map(
            "body", List.of(MobGeometry.box(-7, -5, -11, 14, 12, 23, 106, 38)),
            "neck", List.of(MobGeometry.box(-3, -3, -12, 6, 6, 13, 0, 38)),
            "head", List.of(
                    MobGeometry.box(-4, -5, -7, 8, 8, 8, 0, 0),
                    MobGeometry.box(-2, -2, -12, 4, 3, 5, 12, 17),
                    MobGeometry.box(-1, 1, -12, 2, 1, 1, 0, 0)),
            "hair", List.of(MobGeometry.box(0, -8, -9, 0, 8, 11, 0, 17)),
            "left_wing", List.of(MobGeometry.box(-1, -3, -5.2f, 15, 5, 6, 0, 119)),
            "left_wing1", List.of(MobGeometry.box(-1, 0, -8, 33, 0, 37, 103, 80)),
            "left_wing2", List.of(MobGeometry.box(0, 0, -8, 50, 0, 37, 0, 0)),
            "right_wing", List.of(MobGeometry.box(-14, -3, -5.2f, 15, 5, 6, 0, 119, true)),
            "right_wing1", List.of(MobGeometry.box(-32, 0, -8, 33, 0, 37, 103, 80, true)),
            "right_wing2", List.of(MobGeometry.box(-50, 0, -8, 50, 0, 37, 0, 0, true)),
            "tail1", List.of(MobGeometry.box(-23, 0, 0, 32, 0, 38, 0, 80)),
            "tail2", List.of(MobGeometry.box(-16, 0, 0, 32, 0, 41, 0, 38)),
            "left_leg", List.of(MobGeometry.box(-2, -1, -5, 5, 4, 8, 0, 58)),
            "left_foot", List.of(MobGeometry.box(-2, 0, -5, 4, 3, 5, 22, 66)),
            "right_leg", List.of(MobGeometry.box(-3, -1, -5, 5, 4, 8, 0, 58, true)),
            "right_foot", List.of(MobGeometry.box(-2, 0, -5, 4, 3, 5, 22, 66, true))
    ));

    final Part body;
    final Part neck;
    final Part head;
    final Part hair;
    final Part left_wing;
    final Part left_wing1;
    final Part left_wing2;
    final Part right_wing;
    final Part right_wing1;
    final Part right_wing2;
    final Part tail1;
    final Part tail2;
    final Part left_leg;
    final Part left_foot;
    final Part right_leg;
    final Part right_foot;

    SunbirdModel() {
        this.body = new Part("body", 0.0f, 11.0f, 0.0f);
        this.neck = this.body.add(new Part("neck", 0.0f, -1.0f, -12.0f));
        this.head = this.neck.add(new Part("head", 0.0f, 1.0f, -13.0f));
        this.hair = this.head.add(new Part("hair", 0.0f, -5.0f, 0.0f));
        this.left_wing = this.body.add(new Part("left_wing", 8.0f, -3.0f, -8.0f));
        this.left_wing1 = this.left_wing.add(new Part("left_wing1", 0.0f, -1.0f, 0.0f));
        this.left_wing2 = this.left_wing1.add(new Part("left_wing2", 32.0f, 0.0f, 0.0f));
        this.right_wing = this.body.add(new Part("right_wing", -8.0f, -3.0f, -8.0f));
        this.right_wing1 = this.right_wing.add(new Part("right_wing1", 0.0f, -1.0f, 0.0f));
        this.right_wing2 = this.right_wing1.add(new Part("right_wing2", -32.0f, 0.0f, 0.0f));
        this.tail1 = this.body.add(new Part("tail1", 0.0f, -5.0f, 12.0f));
        this.tail2 = this.tail1.add(new Part("tail2", -6.0f, 0.0f, 38.0f));
        this.left_leg = this.body.add(new Part("left_leg", 3.0f, 8.0f, 8.0f));
        this.left_foot = this.left_leg.add(new Part("left_foot", 0.5f, 3.0f, -2.0f)
                .rotation(0.0436f, 0.0f, 0.0f));
        this.right_leg = this.body.add(new Part("right_leg", -3.0f, 8.0f, 8.0f));
        this.right_foot = this.right_leg.add(new Part("right_foot", -0.5f, 3.0f, -2.0f)
                .rotation(0.0436f, 0.0f, 0.0f));
        this.init(this.body);
    }

    void setupAnim(EntitySunbird entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float flySpeed = 0.2f;
        float flyDegree = 0.6f;
        this.flap(this.right_wing, flySpeed, flyDegree, false, 0f, 0f, ageInTicks, 1);
        this.flap(this.left_wing, flySpeed, flyDegree, true, 0f, 0f, ageInTicks, 1);
        this.flap(this.right_wing2, flySpeed, flyDegree, false, -1.2f, 0f, ageInTicks, 1);
        this.flap(this.left_wing2, flySpeed, flyDegree, true, -1.2f, 0f, ageInTicks, 1);
        this.swing(this.tail1, flySpeed, flyDegree * 0.1f, false, 1f, 0f, ageInTicks, 1);
        this.walk(this.tail1, flySpeed, flyDegree * 0.2f, false, 1f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_leg, flySpeed, flyDegree * 0.2f, false, 3f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.right_leg, flySpeed, flyDegree * 0.2f, false, 3f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, flySpeed, flyDegree * 6, false, limbSwing, limbSwingAmount);
        this.faceTarget(netHeadYaw, headPitch, 1, this.neck, this.head);
        float partialTick = ageInTicks - entity.tickCount;
        float birdPitch = entity.prevBirdPitch + (entity.birdPitch - entity.prevBirdPitch)
                * partialTick;
        this.body.xRot = birdPitch * Mth.DEG_TO_RAD;
    }
}
