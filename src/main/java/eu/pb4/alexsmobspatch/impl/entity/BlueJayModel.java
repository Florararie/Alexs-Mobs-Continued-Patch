package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBlueJay;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelBlueJay} on the server: the same part tree, walking, flying, crest and
 * feeding and singing head motions.
 */
final class BlueJayModel extends MobModel<EntityBlueJay> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2, -4, -4, 4, 4, 7, 0, 0)),
            "leftLeg", List.of(MobGeometry.box(-1.5f, 0, -2, 3, 3, 2, 26, 10)),
            "rightLeg", List.of(MobGeometry.box(-1.5f, 0, -2, 3, 3, 2, 26, 10, true)),
            "tail", List.of(MobGeometry.box(-1.5f, 0, 0, 3, 1, 7, 0, 22)),
            "leftWing", List.of(MobGeometry.box(0, -1, -1, 1, 3, 8, 15, 14)),
            "rightWing", List.of(MobGeometry.box(-1, -1, -1, 1, 3, 8, 15, 14, true)),
            "head", List.of(
                    MobGeometry.box(-2.5f, -3, -3, 5, 4, 5, 23, 0),
                    MobGeometry.box(-1, -1, -6, 2, 2, 3, 26, 16)),
            "crest", List.of(MobGeometry.box(-2.5f, -1, 0, 5, 3, 6, -0.01f, 0, 12, false))
    ));

    final Part body;
    final Part leftLeg;
    final Part rightLeg;
    final Part tail;
    final Part leftWing;
    final Part rightWing;
    final Part head;
    final Part crest;

    BlueJayModel() {
        this.body = new Part("body", 0.0f, 20.8f, 0.0f).rotation(-0.1309f, 0.0f, 0.0f);
        this.leftLeg = this.body.add(new Part("leftLeg", 1.5f, 0.0f, 1.0f)
                .rotation(0.1309f, 0.0f, 0.0f));
        this.rightLeg = this.body.add(new Part("rightLeg", -1.5f, 0.0f, 1.0f)
                .rotation(0.1309f, 0.0f, 0.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -3.0f, 3.0f));
        this.leftWing = this.body.add(new Part("leftWing", 2.0f, -3.0f, -2.0f));
        this.rightWing = this.body.add(new Part("rightWing", -2.0f, -3.0f, -2.0f));
        this.head = this.body.add(new Part("head", 0.0f, -3.0f, -4.0f)
                .rotation(0.2182f, 0.0f, 0.0f));
        this.crest = this.head.add(new Part("crest", 0.0f, -2.0f, -1.0f)
                .rotation(0.3491f, 0.0f, 0.0f));
        this.init(this.body);
    }

    void setupAnim(EntityBlueJay entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float flapSpeed = 0.6f;
        float flapDegree = 0.2f;
        float walkSpeed = 0.95f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float flapAmount = flyProgress * 0.2f
                * (entity.prevFlapAmount
                + (entity.flapAmount - entity.prevFlapAmount) * partialTick);
        float crestAmount = entity.prevCrestAmount
                + (entity.crestAmount - entity.prevCrestAmount) * partialTick;
        float biteProgress = entity.prevAttackProgress
                + (entity.attackProgress - entity.prevAttackProgress) * partialTick;
        float birdPitch = entity.prevBirdPitch
                + (entity.birdPitch - entity.prevBirdPitch) * partialTick;
        this.progressRotationPrev(this.rightWing, flyProgress, rad(-20), 0, rad(20), 5f);
        this.progressRotationPrev(this.leftWing, flyProgress, rad(-20), 0, rad(-20), 5f);
        this.progressRotationPrev(this.body, flyProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.leftLeg, flyProgress, rad(40), 0, 0, 5f);
        this.progressRotationPrev(this.rightLeg, flyProgress, rad(40), 0, 0, 5f);
        this.progressPositionPrev(this.head, flyProgress, 0, 1f, -1f, 5f);
        this.progressPositionPrev(this.body, flyProgress, 0, 1f, 0f, 5f);
        this.progressPositionPrev(this.rightWing, flyProgress, 0, 1f, 1f, 5f);
        this.progressPositionPrev(this.leftWing, flyProgress, 0, 1f, 1f, 5f);
        this.progressPositionPrev(this.rightLeg, flyProgress, 0, -2f, 0f, 5f);
        this.progressPositionPrev(this.leftLeg, flyProgress, 0, -2f, 0f, 5f);
        this.progressRotationPrev(this.rightWing, flapAmount, rad(-70), 0, rad(70), 1f);
        this.progressRotationPrev(this.leftWing, flapAmount, rad(-70), 0, rad(-70), 1f);
        this.progressRotationPrev(this.crest, crestAmount, rad(20), 0, 0, 1f);
        this.progressRotationPrev(this.head, biteProgress, rad(60), 0, 0, 5f);
        this.leftWing.setScale(1f + flyProgress * 0.1f, 1f + flyProgress * 0.1f,
                1f + flyProgress * 0.1f);
        this.rightWing.setScale(1f + flyProgress * 0.1f, 1f + flyProgress * 0.1f,
                1f + flyProgress * 0.1f);
        this.flap(this.leftWing, flapSpeed, flapDegree * 5, true, -1f, 0f, ageInTicks, flapAmount);
        this.flap(this.rightWing, flapSpeed, flapDegree * 5, false, -1f, 0f, ageInTicks, flapAmount);
        this.swing(this.leftWing, flapSpeed, flapDegree * 2, false, 0f, 0f, ageInTicks, flapAmount);
        this.swing(this.rightWing, flapSpeed, flapDegree * 2, false, 0f, 0f, ageInTicks, flapAmount);
        this.walk(this.leftWing, flapSpeed, flapDegree * 2, false, 1f, 0f, ageInTicks, flapAmount);
        this.walk(this.rightWing, flapSpeed, flapDegree * 2, false, 1f, 0f, ageInTicks, flapAmount);
        this.walk(this.tail, flapSpeed, flapDegree * 0.3f, false, -3f, -0.1f, ageInTicks, flapAmount);
        this.bob(this.body, flapSpeed, flapDegree * 10, false, ageInTicks, flapAmount);
        this.bob(this.head, flapSpeed, flapDegree * -6, false, ageInTicks, flapAmount);
        if (flyProgress <= 0.0f) {
            this.bob(this.body, walkSpeed, walkDegree * 1.3f, true, limbSwing, limbSwingAmount);
            this.walk(this.rightLeg, walkSpeed, walkDegree * 1.85f, false, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.leftLeg, walkSpeed, walkDegree * 1.85f, true, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.head, walkSpeed, walkDegree * 0.2f, false, 2f, -0.01f, limbSwing,
                    limbSwingAmount);
            this.walk(this.tail, walkSpeed, walkDegree * 0.5f, false, 1f, 0f, limbSwing,
                    limbSwingAmount);
        }
        this.walk(this.tail, idleSpeed, idleDegree, false, 1f, 0f, ageInTicks, 1);
        this.walk(this.crest, idleSpeed, idleDegree, false, 2f, 0f, ageInTicks, 1);
        this.bob(this.head, idleSpeed, idleDegree * 1.5f, true, ageInTicks, 1);
        this.faceTarget(netHeadYaw, headPitch, 1.3f, this.head);
        this.body.rotateX(birdPitch * flyProgress * 0.2f * Mth.DEG_TO_RAD);
        if (entity.getFeedTime() > 0) {
            this.flap(this.head, 0.4f, 0.4f, false, 1f, 0f, ageInTicks, 1);
        }
        if (entity.getSingTime() > 0) {
            this.flap(this.head, 0.4f, 0.4f, false, 1f, 0f, ageInTicks, 1);
            this.walk(this.crest, 0.4f, 0.3f, false, 1f, 0.1f, ageInTicks, 1);
            this.swing(this.head, 0.4f, 0.4f, false, 2f, 0f, ageInTicks, 1);
            this.head.z += (float) Math.sin(ageInTicks * -0.4 - 1f);
        }
    }
}
