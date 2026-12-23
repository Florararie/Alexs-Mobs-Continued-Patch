package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBoneSerpentPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

/** Port of the bone serpent's head, body and tail models and their swim animation. */
final class BoneSerpentModel<T extends LivingEntity> extends MobModel<T> {
    enum Kind { HEAD, BODY, TAIL }

    static final MobGeometry HEAD_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "hornl", List.of(
                    MobGeometry.box(-0.1f, -3.0f, -5.0f, 5.0f, 5.0f, 16.0f, 61, 42)),
            "hornr", List.of(
                    MobGeometry.box(-4.9f, -3.0f, -5.0f, 5.0f, 5.0f, 16.0f, 61, 42, true)),
            "middlehorn", List.of(
                    MobGeometry.box(-0.1f, -4.0f, -5.0f, 6.0f, 6.0f, 22.0f, 67, 67)),
            "headtop", List.of(
                    MobGeometry.box(-9.0f, -4.5f, -30.0f, 18.0f, 11.0f, 30.0f, 0, 0)),
            "jaw", List.of(
                    MobGeometry.box(-8.0f, -1.5f, -26.0f, 16.0f, 7.0f, 28.0f, 0, 42))));

    static final MobGeometry BODY_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "middle_section", List.of(
                    MobGeometry.box(-2.0f, -9.25f, -8.0f, 4.0f, 2.0f, 16.0f, 2, 50),
                    MobGeometry.box(-9.0f, -7.25f, -8.0f, 18.0f, 15.0f, 16.0f, 0, 0))));

    static final MobGeometry TAIL_GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "tail", List.of(
                    MobGeometry.box(-5.0f, -5.25f, -8.0f, 10.0f, 10.0f, 16.0f, 0, 0),
                    MobGeometry.box(-1.0f, -6.25f, -8.0f, 2.0f, 1.0f, 16.0f, 0, 27))));

    private final Kind kind;
    private final Part head;
    private final Part jaw;
    private final Part middleSection;
    private final Part tail;

    BoneSerpentModel(Kind kind) {
        this.kind = kind;
        Part root = kind == Kind.HEAD ? new Part(null, 0.0f, 0.0f, 0.0f)
                : new Part(null, 0.0f, 24.0f, 0.0f);
        switch (kind) {
            case HEAD -> {
                head = root.add(new Part("head", 0.0f, 16.0f, 8.0f));
                head.add(new Part("hornl", 4.1f, -7.0f, -1.0f)
                        .rotation(0.6545f, 0.3927f, 0.0f));
                head.add(new Part("hornr", -4.1f, -7.0f, -1.0f)
                        .rotation(0.6545f, -0.3927f, 0.0f));
                head.add(new Part("middlehorn", -2.9f, -6.0f, -1.0f)
                        .rotation(0.6545f, 0.0f, 0.0f));
                head.add(new Part("headtop", 0.0f, -2.5f, 0.0f));
                jaw = head.add(new Part("jaw", 0.0f, 2.5f, -2.0f));
                middleSection = null;
                tail = null;
            }
            case BODY -> {
                middleSection = root.add(new Part("middle_section", 0.0f, -7.75f, 0.0f));
                head = null;
                jaw = null;
                tail = null;
            }
            case TAIL -> {
                tail = root.add(new Part("tail", 0.0f, -4.75f, 0.0f));
                head = null;
                jaw = null;
                middleSection = null;
            }
            default -> {
                head = null;
                jaw = null;
                middleSection = null;
                tail = null;
            }
        }
        init(root);
    }

    @Override
    protected void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        switch (this.kind) {
            case HEAD -> {
                this.head.xRot = headPitch * Mth.DEG_TO_RAD;
                this.walk(this.jaw, 0.1f * 0.5f, 0.2f * 0.3f, false, -1.2f, 0.0f,
                        ageInTicks, 1.0f);
                this.head.y += (float) (Math.sin(limbSwing * 0.35f) * limbSwingAmount * 3.0f
                        - limbSwingAmount * 3.0f);
                this.walk(this.jaw, 0.35f, 3.0f * 0.03f, false, -1.2f, 0.0f,
                        limbSwing, limbSwingAmount);
                this.head.y += (float) (Math.sin(ageInTicks * 0.1f) * 0.2f - 0.2f);
            }
            case BODY -> {
                this.middleSection.xRot = headPitch * Mth.DEG_TO_RAD;
                this.middleSection.yRot = netHeadYaw * Mth.DEG_TO_RAD;
                int index = entity instanceof EntityBoneSerpentPart part ? part.getBodyIndex() : 0;
                double walkOffset = (index + 1) * Math.PI * 0.5f;
                this.middleSection.y += (float) (Math.sin(limbSwing * 0.35f - walkOffset)
                        * limbSwingAmount * 3.0f - limbSwingAmount * 3.0f);
                this.middleSection.y += (float) (Math.sin(ageInTicks * 0.2f - walkOffset) * 0.7f
                        - 0.7f);
            }
            case TAIL -> {
                this.tail.xRot = headPitch * Mth.DEG_TO_RAD;
                this.tail.yRot = netHeadYaw * Mth.DEG_TO_RAD;
                int index = entity instanceof EntityBoneSerpentPart part ? part.getBodyIndex() : 0;
                double walkOffset = index + 1;
                this.tail.y += (float) (Math.sin(limbSwing * 0.35f - walkOffset)
                        * limbSwingAmount * 3.0f - limbSwingAmount * 3.0f);
                this.tail.y += (float) (Math.sin(ageInTicks * 0.2f - walkOffset) * 0.7f - 0.7f);
            }
            default -> {
            }
        }
    }
}
