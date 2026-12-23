package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGuster;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelGuster} on the server: the spinning sand tornado and its floating eyes.
 */
final class GusterModel extends MobModel<EntityGuster> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "tornado", List.of(MobGeometry.box(-4, -4, -4, 8, 8, 8, 65, 72)),
            "tornado2", List.of(MobGeometry.box(-8, -4, -8, 16, 8, 16, 0, 72)),
            "tornadomid", List.of(MobGeometry.box(-14, -4, -14, 28, 4, 28, 16, 96)),
            "tornado3", List.of(MobGeometry.box(-12, -4, -12, 24, 8, 24, 0, 39)),
            "tornado4", List.of(MobGeometry.box(-15, -4, -15, 30, 8, 30, 0, 0)),
            "eye_left", List.of(MobGeometry.box(-3, -4, 0, 6, 8, 0, 8, 13)),
            "eye_right", List.of(MobGeometry.box(-3, -4, 0, 6, 8, 0, 8, 13, true))
    ));

    final Part root;
    final Part tornado;
    final Part tornado2;
    final Part tornadomid;
    final Part tornado3;
    final Part tornado4;
    final Part eyes;
    final Part eye_left;
    final Part eye_right;

    GusterModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.tornado = this.root.add(new Part("tornado", 0.0f, -4.0f, 0.0f));
        this.tornado2 = this.tornado.add(new Part("tornado2", 0.0f, -8.0f, 0.0f));
        this.tornadomid = this.tornado2.add(new Part("tornadomid", 0.0f, 6.0f, 0.0f));
        this.tornado3 = this.tornado2.add(new Part("tornado3", 0.0f, -8.0f, 0.0f));
        this.tornado4 = this.tornado3.add(new Part("tornado4", 0.0f, -8.0f, 0.0f));
        this.eyes = this.root.add(new Part(null, 0.0f, -18.0f, -15.0f));
        this.eye_left = this.eyes.add(new Part("eye_left", 4.0f, 0.0f, 0.0f));
        this.eye_right = this.eyes.add(new Part("eye_right", -4.0f, 0.0f, 0.0f));
        this.init(this.root);
    }

    void setupAnim(EntityGuster entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        Part[] tornadoBoxes = new Part[]{this.tornado, this.tornado2, this.tornado3,
                this.tornado4};
        float idleSpeed = 0.1f;
        float idleDegree = 1f;
        float walkSpeed = 0.5f;
        float walkDegree = 1f;
        this.bob(this.root, walkSpeed, walkDegree * 3, false, limbSwing, limbSwingAmount);
        this.chainFlap(tornadoBoxes, walkSpeed, walkDegree * 0.1f, -2, limbSwing,
                limbSwingAmount);
        this.bob(this.root, idleSpeed, idleDegree * 3, false, ageInTicks, 1);
        if (entity.isGooglyEyes()) {
            this.eye_left.y += (float) (Math.sin(ageInTicks * 0.7f - 2) * 1.9);
            this.eye_right.y += (float) (Math.sin(ageInTicks * 0.7f + 2) * 1.9);
        } else {
            this.eye_left.y += (float) (Math.sin(ageInTicks * 0.1f - 2) * 0.9);
            this.eye_right.y += (float) (Math.sin(ageInTicks * 0.1f + 2) * 0.9);
        }
        this.bob(this.eyes, idleSpeed, idleDegree * -3.2f, false, ageInTicks, 1);
        this.eyes.rotateY(netHeadYaw * 0.5f * Mth.DEG_TO_RAD);
        this.eyes.rotateX(headPitch * 0.8f * Mth.DEG_TO_RAD);
        this.tornado.x += (float) (Math.cos(ageInTicks * 0.7f) * 4.0f);
        this.tornado.z += (float) (Math.sin(ageInTicks * 0.7f) * 4.0f);
        this.tornado.x += (float) (Math.cos(ageInTicks * 0.3f) * 2.0f) - this.tornado.x;
        this.tornado.z += (float) (Math.sin(ageInTicks * 0.3f) * 2.0f) - this.tornado.z;
        this.tornadomid.rotateZ((float) (Math.sin(ageInTicks * 0.2f) * 0.1));
        this.tornado.rotateY(-ageInTicks);
        this.tornado2.rotateY(-(this.tornado.yRot + ageInTicks * 0.3f));
        this.tornado3.rotateY(-(this.tornado.yRot + this.tornado2.yRot + ageInTicks * 0.2f));
        this.tornado4.rotateY(-(this.tornado.yRot + this.tornado2.yRot + this.tornado3.yRot
                + ageInTicks * 0.34f));
        this.tornadomid.rotateY(ageInTicks * 0.5f);
        this.eyes.z -= 2 + Math.cos(this.tornado3.yRot);
    }
}
