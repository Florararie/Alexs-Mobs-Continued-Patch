package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityEndergrade;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelEndergrade} on the server: the same part tree, pitch and bite poses and
 * its four-legged walk.
 */
final class EndergradeModel extends MobModel<EntityEndergrade> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "bodymain", List.of(MobGeometry.box(-4.5f, -3.5f, 0, 9, 9, 10, 0, 0)),
            "legbackL", List.of(MobGeometry.box(-1.5f, -1.5f, -2, 3, 7, 4, 11, 45)),
            "legbackR", List.of(MobGeometry.box(-1.5f, -1.5f, -2, 3, 7, 4, 11, 45, true)),
            "legmidL", List.of(MobGeometry.box(-1.5f, -1.5f, -2, 3, 7, 4, 39, 0)),
            "legmidR", List.of(MobGeometry.box(-1.5f, -1.5f, -2, 3, 7, 4, 39, 0, true)),
            "bodyfront", List.of(MobGeometry.box(-4, -3.5f, -8, 8, 8, 8, 25, 29)),
            "head", List.of(MobGeometry.box(-3, -2, -4, 6, 6, 4, 35, 16)),
            "mouth", List.of(MobGeometry.box(-1.5f, -1.5f, -2.5f, 3, 3, 3, 26, 46)),
            "legfrontL", List.of(MobGeometry.box(-1.5f, -1.5f, -2, 3, 7, 4, 0, 37)),
            "legfrontR", List.of(MobGeometry.box(-1.5f, -1.5f, -2, 3, 7, 4, 0, 37, true)),
            "tail", List.of(MobGeometry.box(-4, -1.5f, -2.4f, 7, 7, 9, 0, 20))
    ));

    final Part root;
    final Part bodymain;
    final Part legbackL;
    final Part legbackR;
    final Part legmidL;
    final Part legmidR;
    final Part bodyfront;
    final Part head;
    final Part mouth;
    final Part legfrontL;
    final Part legfrontR;
    final Part tail;

    EndergradeModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.bodymain = this.root.add(new Part("bodymain", 0.0f, -9.0f, -1.0f));
        this.legbackL = this.bodymain.add(new Part("legbackL", 3.5f, 3.5f, 7.0f));
        this.legbackR = this.bodymain.add(new Part("legbackR", -3.5f, 3.5f, 7.0f));
        this.legmidL = this.bodymain.add(new Part("legmidL", 3.5f, 3.5f, 1.0f));
        this.legmidR = this.bodymain.add(new Part("legmidR", -3.5f, 3.5f, 1.0f));
        this.bodyfront = this.bodymain.add(new Part("bodyfront", 0.0f, 0.5f, 0.0f));
        this.head = this.bodyfront.add(new Part("head", 0.0f, -0.5f, -8.0f));
        this.mouth = this.head.add(new Part("mouth", 0.0f, 1.5f, -4.5f));
        this.legfrontL = this.bodyfront.add(new Part("legfrontL", 3.5f, 3.0f, -5.0f));
        this.legfrontR = this.bodyfront.add(new Part("legfrontR", -3.5f, 3.0f, -5.0f));
        this.tail = this.bodymain.add(new Part("tail", 0.5f, -1.0f, 9.9f)
                .rotation(-0.1745f, 0.0f, 0.0f));
        this.init(this.root);
    }

    void setupAnim(EntityEndergrade entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        Part[] bodyParts = {this.bodyfront, this.bodymain, this.tail};
        Part[] legPartsRight = {this.legfrontR, this.legmidR, this.legbackR};
        Part[] legPartsLeft = {this.legfrontL, this.legmidL, this.legbackL};
        float walkSpeed = 1.7f;
        float walkDegree = 0.7f;
        float partialTick = ageInTicks - entity.tickCount;
        float birdPitch = entity.prevTartigradePitch
                + (entity.tartigradePitch - entity.prevTartigradePitch) * partialTick;
        float biteProgress = entity.prevBiteProgress
                + (entity.biteProgress - entity.prevBiteProgress) * partialTick;
        this.mouth.setScale(1.0f, 1.0f, 1.0f + biteProgress * 0.4f);
        this.bodymain.rotateX(birdPitch * Mth.DEG_TO_RAD);
        this.mouth.z = -3.0f - biteProgress * 0.2f;
        this.chainWave(bodyParts, walkSpeed, walkDegree * 0.3f, -1, limbSwing, limbSwingAmount);
        this.chainWave(legPartsRight, walkSpeed, walkDegree, -1, limbSwing, limbSwingAmount);
        this.chainWave(legPartsLeft, walkSpeed, walkDegree, -1, limbSwing, limbSwingAmount);
        this.chainFlap(legPartsRight, walkSpeed, walkDegree, 3, limbSwing, limbSwingAmount);
        this.chainFlap(legPartsLeft, walkSpeed, -walkDegree, 3, limbSwing, limbSwingAmount);
        this.swing(this.tail, walkSpeed, walkDegree * 0.5f, false, 0f, 0f, limbSwing, limbSwingAmount);
    }
}
