package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCockroach;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelCockroach} on the server: the six-legged insect with its dancing, wing
 * flap and headless poses.
 */
final class CockroachModel extends MobModel<EntityCockroach> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "abdomen", List.of(MobGeometry.box(-2, -0.9f, -2, 4, 2, 9, 0, 12)),
            "left_leg_front", List.of(MobGeometry.box(0, 0, 0, 7, 0, 3, 0, 24)),
            "right_leg_front", List.of(MobGeometry.box(-7, 0, 0, 7, 0, 3, 0, 24, true)),
            "left_leg_back", List.of(MobGeometry.box(0, 0, 0, 7, 0, 5, 18, 12)),
            "right_leg_back", List.of(MobGeometry.box(-7, 0, 0, 7, 0, 5, 18, 12, true)),
            "left_leg_mid", List.of(MobGeometry.box(0, 0, 0, 7, 0, 4, 23, 20)),
            "right_leg_mid", List.of(MobGeometry.box(-7, 0, 0, 7, 0, 4, 23, 20, true)),
            "left_wing", List.of(MobGeometry.box(0, 0, 0, 3, 1, 10, 0, 0)),
            "right_wing", List.of(MobGeometry.box(-3, 0, 0, 3, 1, 10, 0, 0, true)),
            "neck", List.of(MobGeometry.box(-2.5f, -1.6f, -2, 5, 3, 2, 21, 25)),
            "head", List.of(MobGeometry.box(-1.5f, -1, -2, 3, 2, 2, 0, 28)),
            "left_antenna", List.of(MobGeometry.box(0, 0, -8, 5, 0, 8, 17, 0)),
            "right_antenna", List.of(MobGeometry.box(-5, 0, -8, 5, 0, 8, 17, 0, true))
    ));

    final Part abdomen;
    final Part left_leg_front;
    final Part right_leg_front;
    final Part left_leg_back;
    final Part right_leg_back;
    final Part left_leg_mid;
    final Part right_leg_mid;
    final Part left_wing;
    final Part right_wing;
    final Part neck;
    final Part head;
    final Part left_antenna;
    final Part right_antenna;

    CockroachModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.abdomen = root.add(new Part("abdomen", 0.0f, -1.6f, -1.0f));
        this.left_leg_front = this.abdomen.add(new Part("left_leg_front", 1.5f, 0.6f, -2.0f))
                .rotation(0.0f, 0.0f, 0.1309f);
        this.right_leg_front = this.abdomen.add(new Part("right_leg_front", -1.5f, 0.6f, -2.0f))
                .rotation(0.0f, 0.0f, -0.1309f);
        this.left_leg_back = this.abdomen.add(new Part("left_leg_back", 1.5f, 0.6f, 3.0f))
                .rotation(-0.0436f, -0.5236f, 0.1745f);
        this.right_leg_back = this.abdomen.add(new Part("right_leg_back", -1.5f, 0.6f, 3.0f))
                .rotation(-0.0436f, 0.5236f, -0.1745f);
        this.left_leg_mid = this.abdomen.add(new Part("left_leg_mid", 1.5f, 0.6f, 0.0f))
                .rotation(-0.0436f, -0.2182f, 0.1309f);
        this.right_leg_mid = this.abdomen.add(new Part("right_leg_mid", -1.5f, 0.6f, 0.0f))
                .rotation(-0.0436f, 0.2182f, -0.1309f);
        this.left_wing = this.abdomen.add(new Part("left_wing", 0.0f, -1.4f, -2.0f));
        this.right_wing = this.abdomen.add(new Part("right_wing", 0.0f, -1.4f, -2.0f));
        this.neck = this.abdomen.add(new Part("neck", 0.0f, 0.0f, -2.0f));
        this.head = this.neck.add(new Part("head", 0.0f, -0.1f, -2.0f));
        this.left_antenna = this.head.add(new Part("left_antenna", 0.1f, -1.0f, -2.0f))
                .rotation(-0.2182f, -0.2618f, 0.1309f);
        this.right_antenna = this.head.add(new Part("right_antenna", -0.1f, -1.0f, -2.0f))
                .rotation(-0.2182f, 0.2618f, -0.1309f);
        this.init(root);
    }

    void setupAnim(EntityCockroach entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.25f;
        float idleDegree = 0.25f;
        float flySpeed = 0.5f;
        float flyDegree = 0.5f;
        float walkSpeed = 1.25f;
        float walkDegree = 0.5f;
        float partialTick = 1.0f;
        float danceProgress = entity.prevDanceProgress
                + (entity.danceProgress - entity.prevDanceProgress) * partialTick;
        this.progressRotationPrev(this.abdomen, danceProgress, rad(-70), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg_front, danceProgress, 0, rad(-10), 0, 5f);
        this.progressRotationPrev(this.right_leg_front, danceProgress, 0, rad(10), 0, 5f);
        this.progressRotationPrev(this.left_leg_mid, danceProgress, 0, rad(-10), 0, 5f);
        this.progressRotationPrev(this.right_leg_mid, danceProgress, 0, rad(10), 0, 5f);
        this.progressPositionPrev(this.abdomen, danceProgress, 0, -15, 2, 5f);
        if (danceProgress > 0) {
            this.walk(this.left_antenna, 0.5f, 0.5f, false, -1, -0.05f, ageInTicks, 1);
            this.walk(this.right_antenna, 0.5f, 0.5f, false, -1, -0.05f, ageInTicks, 1);
            if (entity.hasMaracas()) {
                this.swing(this.abdomen, 0.5f, 0.15f, false, 0, 0f, ageInTicks, 1);
                this.flap(this.abdomen, 0.5f, 0.15f, false, 1, 0f, ageInTicks, 1);
                this.bob(this.abdomen, 0.25f, 10f, true, ageInTicks, 1);
                this.swing(this.right_leg_front, 0.5f, 0.5f, false, 0, -0.05f, ageInTicks, 1);
                this.swing(this.left_leg_front, 0.5f, 0.5f, false, 0, -0.05f, ageInTicks, 1);
                this.swing(this.right_leg_mid, 0.5f, 0.5f, false, 2, -0.05f, ageInTicks, 1);
                this.swing(this.left_leg_mid, 0.5f, 0.5f, false, 2, -0.05f, ageInTicks, 1);
            } else {
                float spinDegree = Mth.wrapDegrees(ageInTicks * 15f);
                this.abdomen.rotateY((float) (Math.toRadians(spinDegree) * danceProgress * 0.2f));
                this.bob(this.abdomen, 0.25f, 10f, true, ageInTicks, 1);
            }
        }
        this.swing(this.left_antenna, idleSpeed, idleDegree, true, 1, -0.1f, ageInTicks, 1);
        this.swing(this.right_antenna, idleSpeed, idleDegree, false, 1, -0.1f, ageInTicks, 1);
        this.walk(this.left_antenna, idleSpeed, idleDegree * 0.25f, false, -1, -0.05f, ageInTicks, 1);
        this.walk(this.right_antenna, idleSpeed, idleDegree * 0.25f, false, -1, -0.05f, ageInTicks, 1);
        this.walk(this.head, idleSpeed * 0.5f, idleDegree * 0.5f, false, 0, 0.1f, ageInTicks, 1);
        if (entity.randomWingFlapTick > 0) {
            this.swing(this.left_wing, flySpeed * 3.3f, flyDegree * 0.6f, true, 0, -0.2f, ageInTicks, 1);
            this.swing(this.right_wing, flySpeed * 3.3f, flyDegree * 0.6f, false, 0, -0.2f, ageInTicks, 1);
        }
        this.swing(this.right_leg_front, walkSpeed, walkDegree, false, -1, 0f, limbSwing, limbSwingAmount);
        this.swing(this.right_leg_back, walkSpeed, walkDegree, false, 1, 0f, limbSwing, limbSwingAmount);
        this.swing(this.left_leg_mid, walkSpeed, walkDegree, false, 0, 0f, limbSwing, limbSwingAmount);
        this.bob(this.abdomen, walkSpeed, walkDegree * 2.5f, true, limbSwing, limbSwingAmount);
        this.swing(this.left_leg_front, walkSpeed, walkDegree, true, 1, 0f, limbSwing, limbSwingAmount);
        this.swing(this.left_leg_back, walkSpeed, walkDegree, true, -1, 0f, limbSwing, limbSwingAmount);
        this.swing(this.right_leg_mid, walkSpeed, walkDegree, true, 0, 0f, limbSwing, limbSwingAmount);
        this.faceTarget(netHeadYaw, headPitch, 1, this.head);
        boolean headless = entity.isHeadless();
        this.head.showModel = !headless;
        this.left_antenna.showModel = !headless;
        this.right_antenna.showModel = !headless;
        boolean wings = !entity.isBaby();
        this.left_wing.showModel = wings;
        this.right_wing.showModel = wings;
    }
}
