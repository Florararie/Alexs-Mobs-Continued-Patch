package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityAnaconda;
import com.github.alexthe666.alexsmobs.entity.EntityAnacondaPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

/** The anaconda models, ported from the mod's {@code ModelAnaconda}. */
final class AnacondaModel<T extends LivingEntity> extends MobModel<T> {
    enum Kind {
        HEAD, NECK, BODY, TAIL
    }

    static final MobGeometry HEAD_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "part", List.of(
                    MobGeometry.box(-3.5f, -3.0f, -9.0f, 7.0f, 3.0f, 10.0f, 62, 32),
                    MobGeometry.box(-3.5f, -1.0f, -9.0f, 7.0f, 0.0f, 10.0f, 67, 0)),
            "jaw", List.of(
                    MobGeometry.box(-3.5f, -1.0f, -9.0f, 7.0f, 4.0f, 10.0f, 52, 55),
                    MobGeometry.box(-3.5f, 0.0f, -9.0f, 7.0f, 0.0f, 10.0f, 66, 11))));
    static final MobGeometry NECK_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "part", List.of(MobGeometry.box(-3.0f, -3.0f, -8.0f, 6.0f, 6.0f, 16.0f, 33, 32))));
    static final MobGeometry BODY_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "part", List.of(MobGeometry.box(-4.0f, -4.0f, 0.0f, 8.0f, 7.0f, 16.0f, 33, 8))));
    static final MobGeometry TAIL_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "part", List.of(MobGeometry.box(-1.5f, -2.0f, 0.0f, 3.0f, 4.0f, 16.0f, 29, 55))));

    private final Kind kind;
    final Part part;
    final Part jaw;

    AnacondaModel(Kind kind) {
        this.kind = kind;
        root = new Part(null, 0.0f, 21.0f, 0.0f);
        switch (kind) {
            case HEAD -> {
                part = root.add(new Part("part", 0.0f, 0.0f, 0.0f));
                jaw = part.add(new Part("jaw", 0.0f, 0.0f, 0.0f));
            }
            case NECK -> {
                part = root.add(new Part("part", 0.0f, 0.0f, 0.0f));
                jaw = null;
            }
            case BODY -> {
                part = root.add(new Part("part", 0.0f, 0.0f, -8.0f));
                jaw = null;
            }
            case TAIL -> {
                part = root.add(new Part("part", 0.0f, 0.0f, -7.0f));
                jaw = null;
            }
            default -> {
                part = root.add(new Part("part", 0.0f, 0.0f, 0.0f));
                jaw = null;
            }
        }
        init(root);
    }

    @Override
    protected void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float strangle = 0.0f;
        if (jaw != null && entity instanceof EntityAnaconda anaconda) {
            strangle = anaconda.getStrangleProgress(1.0f);
            progressPositionPrev(part, strangle, 0.0f, 4.0f, 0.0f, 5.0f);
            progressPositionPrev(jaw, strangle, 0.0f, 0.0f, 1.0f, 5.0f);
            progressRotationPrev(part, strangle, rad(10), 0.0f, 0.0f, 5.0f);
            progressRotationPrev(jaw, strangle, rad(160), 0.0f, 0.0f, 5.0f);
            part.rotateY(netHeadYaw * Mth.DEG_TO_RAD);
            part.rotateX(Math.min(0.0f, headPitch * Mth.DEG_TO_RAD));
            part.x += Mth.sin(limbSwing) * 2.0f * limbSwingAmount;
            walk(part, 0.7f, 0.2f, false, 1.0f, 0.05f, ageInTicks, strangle * 0.2f);
            walk(jaw, 0.7f, 0.4f, true, 1.0f, -0.05f, ageInTicks, strangle * 0.2f);
        } else if (entity instanceof EntityAnacondaPart partEntity) {
            float f = partEntity.getBodyIndex() % 2 == 1 ? 1.0f : 1.01f;
            float swell = partEntity.getSwellLerp(1.0f) * 0.15f;
            part.setScale(f + swell, f + swell, f);
        }
    }
}
