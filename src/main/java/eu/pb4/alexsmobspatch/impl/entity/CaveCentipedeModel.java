package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCentipedeBody;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

/** Port of the cave centipede's head, body and tail models and leg animation. */
final class CaveCentipedeModel<T extends LivingEntity> extends MobModel<T> {
    enum Kind { HEAD, BODY, TAIL }

    static final MobGeometry HEAD_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "head", List.of(
                    MobGeometry.box(-7.0f, -3.125f, -5.375f, 14.0f, 7.0f, 13.0f, 0, 62)),
            "head2", List.of(
                    MobGeometry.box(-2.0f, -1.0f, -1.0f, 4.0f, 2.0f, 2.0f, 0, 0)),
            "antenna_left_r1", List.of(
                    MobGeometry.box(-1.0f, 0.0f, -1.0f, 23.0f, 0.0f, 10.0f, 55, 17)),
            "antenna_right_r1", List.of(
                    MobGeometry.box(-22.0f, 0.0f, -1.0f, 23.0f, 0.0f, 10.0f, 55, 17, true)),
            "fangs", List.of(
                    MobGeometry.box(-7.0f, 0.0f, -5.0f, 14.0f, 0.0f, 6.0f, 62, 28))));

    static final MobGeometry BODY_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-8.0f, -5.4f, -8.0f, 16.0f, 10.0f, 16.0f, 0, 0)),
            "leftLegBodyF", List.of(
                    MobGeometry.box(0.0f, -2.0f, -1.0f, 10.0f, 3.0f, 2.0f, 42, 62)),
            "leftLeg2BodyF", List.of(
                    MobGeometry.box(-5.0f, -4.0f, -0.1f, 15.0f, 6.0f, 0.0f, 0, 53)),
            "rightLegBodyF", List.of(
                    MobGeometry.box(-10.0f, -2.0f, -1.0f, 10.0f, 3.0f, 2.0f, 42, 62, true)),
            "rightLegBodyF2", List.of(
                    MobGeometry.box(-10.0f, -4.0f, -0.1f, 15.0f, 6.0f, 0.0f, 0, 53, true)),
            "leftLegBodyB", List.of(
                    MobGeometry.box(0.0f, -2.0f, -1.0f, 10.0f, 3.0f, 2.0f, 42, 62)),
            "leftLeg2BodyB", List.of(
                    MobGeometry.box(-5.0f, -4.0f, -0.1f, 15.0f, 6.0f, 0.0f, 0, 53)),
            "rightLegBodyB", List.of(
                    MobGeometry.box(-10.0f, -2.0f, -1.0f, 10.0f, 3.0f, 2.0f, 42, 62, true)),
            "rightLegBodyB2", List.of(
                    MobGeometry.box(-10.0f, -4.0f, -0.1f, 15.0f, 6.0f, 0.0f, 0, 53, true))));

    static final MobGeometry TAIL_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "tail", List.of(
                    MobGeometry.box(-7.0f, -4.2f, -8.0f, 14.0f, 9.0f, 16.0f, 0, 27)),
            "leftLegTailF", List.of(
                    MobGeometry.box(0.0f, -2.0f, -1.0f, 10.0f, 3.0f, 2.0f, 42, 62)),
            "leftLeg2TailF", List.of(
                    MobGeometry.box(-5.0f, -4.0f, 0.0f, 15.0f, 6.0f, 0.0f, 0, 53)),
            "rightLegTailF", List.of(
                    MobGeometry.box(-10.0f, -2.0f, -1.0f, 10.0f, 3.0f, 2.0f, 42, 62, true)),
            "rightLeg2TailF", List.of(
                    MobGeometry.box(-10.0f, -4.0f, 0.0f, 15.0f, 6.0f, 0.0f, 0, 53, true)),
            "leftLegTailB", List.of(
                    MobGeometry.box(0.0f, -2.0f, -1.0f, 10.0f, 3.0f, 2.0f, 42, 62)),
            "leftLegTailB2", List.of(
                    MobGeometry.box(-5.0f, -4.0f, 0.0f, 15.0f, 6.0f, 0.0f, 0, 53)),
            "rightLegTailB", List.of(
                    MobGeometry.box(-10.0f, -2.0f, -1.0f, 10.0f, 3.0f, 2.0f, 42, 62, true)),
            "rightLegTailB2", List.of(
                    MobGeometry.box(-10.0f, -4.0f, 0.0f, 15.0f, 6.0f, 0.0f, 0, 53, true)),
            "leftTail", List.of(
                    MobGeometry.box(-0.5f, -1.1f, -1.0f, 2.0f, 3.0f, 12.0f, 62, 35)),
            "leftTailEnd", List.of(
                    MobGeometry.box(0.5f, -1.1f, -1.0f, 0.0f, 8.0f, 23.0f, 38, 30)),
            "rightTail", List.of(
                    MobGeometry.box(-1.5f, -1.1f, -1.0f, 2.0f, 3.0f, 12.0f, 62, 35, true)),
            "rightTailEnd", List.of(
                    MobGeometry.box(-0.5f, -1.1f, -1.0f, 0.0f, 8.0f, 23.0f, 38, 30, true))));

    private final Kind kind;
    private Part head;
    private Part head2;
    private Part fangs;
    private Part antennaLeft;
    private Part antennaRight;
    private Part body;
    private Part leftLegBodyF;
    private Part leftLeg2BodyF;
    private Part rightLegBodyF;
    private Part rightLegBodyF2;
    private Part leftLegBodyB;
    private Part leftLeg2BodyB;
    private Part rightLegBodyB;
    private Part rightLegBodyB2;
    private Part tail;
    private Part leftLegTailF;
    private Part leftLeg2TailF;
    private Part rightLegTailF;
    private Part rightLeg2TailF;
    private Part leftLegTailB;
    private Part leftLegTailB2;
    private Part rightLegTailB;
    private Part rightLegTailB2;
    private Part leftTail;
    private Part rightTail;

    CaveCentipedeModel(Kind kind) {
        this.kind = kind;
        Part root = new Part(null, 0.0f, 24.0f, 21.0f);
        this.head = null;
        this.head2 = null;
        this.fangs = null;
        this.antennaLeft = null;
        this.antennaRight = null;
        this.body = null;
        this.leftLegBodyF = null;
        this.leftLeg2BodyF = null;
        this.rightLegBodyF = null;
        this.rightLegBodyF2 = null;
        this.leftLegBodyB = null;
        this.leftLeg2BodyB = null;
        this.rightLegBodyB = null;
        this.rightLegBodyB2 = null;
        this.tail = null;
        this.leftLegTailF = null;
        this.leftLeg2TailF = null;
        this.rightLegTailF = null;
        this.rightLeg2TailF = null;
        this.leftLegTailB = null;
        this.leftLegTailB2 = null;
        this.rightLegTailB = null;
        this.rightLegTailB2 = null;
        this.leftTail = null;
        this.rightTail = null;
        switch (kind) {
            case HEAD -> {
                head = root.add(new Part("head", 0.0f, -7.875f, -20.625f));
                head2 = head.add(new Part("head2", 0.0f, -2.125f, -6.375f));
                var antennaLeft = head.add(new Part(null, 1.2f, -2.125f, -5.775f)
                        .rotation(-0.2618f, 0.48f, -0.2618f));
                antennaLeft.add(new Part("antenna_left_r1", 0.5f, 0.0f, 0.0f)
                        .rotation(0.1309f, 0.0f, 0.0873f));
                var antennaRight = head.add(new Part(null, -1.2f, -2.125f, -5.775f)
                        .rotation(-0.2618f, -0.48f, 0.2618f));
                antennaRight.add(new Part("antenna_right_r1", -0.5f, 0.0f, 0.0f)
                        .rotation(0.1309f, 0.0f, -0.0873f));
                fangs = head.add(new Part("fangs", 0.0f, 1.875f, -6.375f));
                // Local fields are assigned through the final references above where used.
                this.antennaLeft = antennaLeft;
                this.antennaRight = antennaRight;
            }
            case BODY -> {
                body = root.add(new Part("body", 0.0f, -7.6f, -21.0f));
                leftLegBodyF = body.add(new Part("leftLegBodyF", 7.6f, 3.6f, 5.0f)
                        .rotation(0.0f, 0.0f, -0.5672f));
                leftLeg2BodyF = leftLegBodyF.add(new Part("leftLeg2BodyF", 9.1f, 0.5f, 0.1f)
                        .rotation(0.0f, 0.0f, 1.4835f));
                rightLegBodyF = body.add(new Part("rightLegBodyF", -7.6f, 3.6f, 5.0f)
                        .rotation(0.0f, 0.0f, 0.5672f));
                rightLegBodyF2 = rightLegBodyF.add(new Part("rightLegBodyF2", -9.1f, 0.5f, 0.1f)
                        .rotation(0.0f, 0.0f, -1.4835f));
                leftLegBodyB = body.add(new Part("leftLegBodyB", 7.6f, 3.6f, -5.0f)
                        .rotation(0.0f, 0.0f, -0.5672f));
                leftLeg2BodyB = leftLegBodyB.add(new Part("leftLeg2BodyB", 9.1f, 0.5f, 0.1f)
                        .rotation(0.0f, 0.0f, 1.4835f));
                rightLegBodyB = body.add(new Part("rightLegBodyB", -7.6f, 3.6f, -5.0f)
                        .rotation(0.0f, 0.0f, 0.5672f));
                rightLegBodyB2 = rightLegBodyB.add(new Part("rightLegBodyB2", -9.1f, 0.5f, 0.1f)
                        .rotation(0.0f, 0.0f, -1.4835f));
            }
            case TAIL -> {
                tail = root.add(new Part("tail", 0.0f, -7.6f, -21.0f));
                leftLegTailF = tail.add(new Part("leftLegTailF", 6.6f, 3.6f, -5.0f)
                        .rotation(0.2269f, -0.1833f, -0.5585f));
                leftLeg2TailF = leftLegTailF.add(new Part("leftLeg2TailF", 9.1f, 0.5f, 0.1f)
                        .rotation(0.0f, 0.0f, 1.4835f));
                rightLegTailF = tail.add(new Part("rightLegTailF", -6.6f, 3.6f, -5.0f)
                        .rotation(0.2269f, 0.1833f, 0.5585f));
                rightLeg2TailF = rightLegTailF.add(new Part("rightLeg2TailF", -9.1f, 0.5f, 0.1f)
                        .rotation(0.0f, 0.0f, -1.4835f));
                leftLegTailB = tail.add(new Part("leftLegTailB", 6.6f, 3.6f, 4.0f)
                        .rotation(0.4977f, -0.6749f, -0.7314f));
                leftLegTailB2 = leftLegTailB.add(new Part("leftLegTailB2", 9.1f, 0.5f, 0.1f)
                        .rotation(0.0f, 0.0f, 1.4835f));
                rightLegTailB = tail.add(new Part("rightLegTailB", -6.6f, 3.6f, 4.0f)
                        .rotation(0.4977f, 0.6749f, 0.7314f));
                rightLegTailB2 = rightLegTailB.add(new Part("rightLegTailB2", -9.1f, 0.5f, 0.1f)
                        .rotation(0.0f, 0.0f, -1.4835f));
                leftTail = tail.add(new Part("leftTail", 2.5f, -0.1f, 8.0f)
                        .rotation(0.3054f, 0.3927f, 0.0f));
                leftTail.add(new Part("leftTailEnd", 0.0f, 0.0f, 11.0f)
                        .rotation(-0.5672f, 0.0f, 0.0f));
                rightTail = tail.add(new Part("rightTail", -2.5f, -0.1f, 8.0f)
                        .rotation(0.3054f, -0.3927f, 0.0f));
                rightTail.add(new Part("rightTailEnd", 0.0f, 0.0f, 11.0f)
                        .rotation(-0.5672f, 0.0f, 0.0f));
            }
        }
        init(root);
    }

    @Override
    protected void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float walkSpeed = 1.5f;
        float walkDegree = 0.85f;
        float idleSpeed = 0.25f;
        float idleDegree = 0.35f;
        if (entity.deathTime > 0) {
            limbSwing = ageInTicks;
            limbSwingAmount = 1.0f;
        }
        switch (kind) {
            case HEAD -> {
                this.swing(antennaLeft, idleSpeed, idleDegree, true, 1.0f, -0.1f,
                        ageInTicks, 1.0f);
                this.swing(antennaRight, idleSpeed, idleDegree, false, 1.0f, -0.1f,
                        ageInTicks, 1.0f);
                this.swing(fangs, idleSpeed, idleDegree * 0.1f, false, 0.0f, 0.0f,
                        ageInTicks, 1.0f);
                this.fangs.z = -6.2f;
            }
            case BODY -> {
                if (entity instanceof EntityCentipedeBody centipede) {
                    float offset = (float) ((centipede.getBodyIndex() + 1) * Math.PI * 0.5f);
                    double walkOffset = offset * Math.PI * 0.5f;
                    this.swing(leftLegBodyF, walkSpeed, walkDegree, true, offset, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.flap(leftLeg2BodyF, walkSpeed, walkDegree * 0.5f, true, offset, 0.1f,
                            limbSwing, limbSwingAmount);
                    this.swing(leftLegBodyB, walkSpeed, walkDegree, true, offset + 0.5f, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.flap(leftLeg2BodyB, walkSpeed, walkDegree * 0.5f, true, offset + 0.5f, 0.1f,
                            limbSwing, limbSwingAmount);
                    this.swing(rightLegBodyF, walkSpeed, walkDegree, false, offset, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.flap(rightLegBodyF2, walkSpeed, walkDegree * 0.5f, false, offset, 0.1f,
                            limbSwing, limbSwingAmount);
                    this.swing(rightLegBodyB, walkSpeed, walkDegree, false, offset + 0.5f, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.flap(rightLegBodyB2, walkSpeed, walkDegree * 0.5f, false, offset + 0.5f, 0.1f,
                            limbSwing, limbSwingAmount);
                    this.body.y += (float) (Math.sin(limbSwing * walkSpeed - walkOffset)
                            * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);
                    this.body.y += (float) (Math.sin(ageInTicks * 0.1f - walkOffset) * 0.01f);
                }
            }
            case TAIL -> {
                if (entity instanceof EntityCentipedeBody centipede) {
                    float offset = (float) ((centipede.getBodyIndex() + 1) * Math.PI * 0.5f);
                    double walkOffset = offset * Math.PI * 0.5f;
                    this.swing(leftLegTailF, walkSpeed, walkDegree, true, offset, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.flap(leftLeg2TailF, walkSpeed, walkDegree * 0.5f, true, offset, 0.1f,
                            limbSwing, limbSwingAmount);
                    this.swing(leftLegTailB, walkSpeed, walkDegree, true, offset + 0.5f, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.flap(leftLegTailB2, walkSpeed, walkDegree * 0.5f, true, offset + 0.5f, 0.1f,
                            limbSwing, limbSwingAmount);
                    this.swing(rightLegTailF, walkSpeed, walkDegree, false, offset, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.flap(rightLeg2TailF, walkSpeed, walkDegree * 0.5f, false, offset, 0.1f,
                            limbSwing, limbSwingAmount);
                    this.swing(rightLegTailB, walkSpeed, walkDegree, false, offset + 0.5f, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.flap(rightLegTailB2, walkSpeed, walkDegree * 0.5f, false, offset + 0.5f, 0.1f,
                            limbSwing, limbSwingAmount);
                    this.tail.y += (float) (Math.sin(limbSwing * walkSpeed - walkOffset)
                            * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);
                    this.tail.y += (float) (Math.sin(ageInTicks * 0.1f - walkOffset) * 0.01f);
                    this.swing(leftTail, walkSpeed, walkDegree * 0.2f, true, offset + 1.0f, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.swing(rightTail, walkSpeed, walkDegree * 0.2f, false, offset + 1.0f, 0.0f,
                            limbSwing, limbSwingAmount);
                    this.walk(leftTail, idleSpeed, idleDegree, true, offset + 1.5f, -0.5f,
                            ageInTicks, 1.0f);
                    this.walk(rightTail, idleSpeed, idleDegree, false, offset + 1.5f, 0.5f,
                            ageInTicks, 1.0f);
                }
            }
        }
    }
}
