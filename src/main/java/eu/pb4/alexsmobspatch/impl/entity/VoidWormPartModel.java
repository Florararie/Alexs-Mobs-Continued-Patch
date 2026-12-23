package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityVoidWormPart;

import java.util.List;

/** Port of the void worm's body and tail segment models. */
final class VoidWormPartModel extends MobModel<EntityVoidWormPart> {
    enum Kind { BODY, TAIL }

    static final MobGeometry BODY_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-7.0f, -12.0f, 0.0f, 14.0f, 26.0f, 21.0f, 0, 0)),
            "frillstop_left_r1", List.of(
                    MobGeometry.box(0.0f, -8.0f, -10.0f, 0.0f, 8.0f, 21.0f, 0, 48)),
            "frillstop_right_r1", List.of(
                    MobGeometry.box(0.0f, -8.0f, -10.0f, 0.0f, 8.0f, 21.0f, 0, 48, true)),
            "frillsbottom_left_r1", List.of(
                    MobGeometry.box(0.0f, -8.0f, -10.0f, 0.0f, 8.0f, 21.0f, 0, 48)),
            "frillsbottom_right_r1", List.of(
                    MobGeometry.box(0.0f, -8.0f, -10.0f, 0.0f, 8.0f, 21.0f, 0, 48, true))));

    static final MobGeometry TAIL_GEOMETRY = new MobGeometry(256, 256, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-8.0f, -19.0f, 0.0f, 16.0f, 38.0f, 35.0f, 0, 0)),
            "frillstop_left", List.of(
                    MobGeometry.box(0.0f, -14.0f, -16.0f, 0.0f, 14.0f, 38.0f, 65, 36)),
            "frillstop_right", List.of(
                    MobGeometry.box(0.0f, -14.0f, -16.0f, 0.0f, 14.0f, 38.0f, 65, 36, true)),
            "frillsbottom_left", List.of(
                    MobGeometry.box(0.0f, -14.0f, -16.0f, 0.0f, 14.0f, 38.0f, 65, 36)),
            "frillsbottom_right", List.of(
                    MobGeometry.box(0.0f, -14.0f, -16.0f, 0.0f, 14.0f, 38.0f, 65, 36, true))));

    private final Kind kind;
    private final Part root;
    private final Part body;

    VoidWormPartModel(Kind kind) {
        this.kind = kind;
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        if (kind == Kind.TAIL) {
            this.body = root.add(new Part("body", 0.0f, -19.0f, -16.0f));
            body.add(new Part("frillstop_left", 8.0f, -19.0f, 16.0f)
                    .rotation(0.0f, 0.0f, 0.7854f));
            body.add(new Part("frillstop_right", -8.0f, -19.0f, 16.0f)
                    .rotation(0.0f, 0.0f, -0.7854f));
            body.add(new Part("frillsbottom_left", 8.0f, 19.0f, 16.0f)
                    .rotation(0.0f, 0.0f, 2.5307f));
            body.add(new Part("frillsbottom_right", -8.0f, 19.0f, 16.0f)
                    .rotation(0.0f, 0.0f, -2.5307f));
        } else {
            this.body = root.add(new Part("body", 0.0f, -14.0f, -10.0f));
            var topLeft = body.add(new Part(null, 7.0f, -12.0f, 10.0f));
            topLeft.add(new Part("frillstop_left_r1", 0.0f, 0.0f, 0.0f)
                    .rotation(0.0f, 0.0f, 0.7854f));
            var topRight = body.add(new Part(null, -7.0f, -12.0f, 10.0f));
            topRight.add(new Part("frillstop_right_r1", 0.0f, 0.0f, 0.0f)
                    .rotation(0.0f, 0.0f, -0.7854f));
            var bottomLeft = body.add(new Part(null, 7.0f, 14.0f, 10.0f)
                    .rotation(0.0f, 0.0f, 1.6581f));
            bottomLeft.add(new Part("frillsbottom_left_r1", 0.0f, 0.0f, 0.0f)
                    .rotation(0.0f, 0.0f, 0.7854f));
            var bottomRight = body.add(new Part(null, -7.0f, 14.0f, 10.0f)
                    .rotation(0.0f, 0.0f, -1.6581f));
            bottomRight.add(new Part("frillsbottom_right_r1", 0.0f, 0.0f, 0.0f)
                    .rotation(0.0f, 0.0f, -0.7854f));
        }
        init(root);
    }

    @Override
    protected void setupAnim(EntityVoidWormPart entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        if (this.kind == Kind.BODY) {
            this.root.rotateX(headPitch * net.minecraft.util.Mth.DEG_TO_RAD);
        }
        float partial = ageInTicks - entity.tickCount;
        float yawAmount = (entity.prevWormAngle
                + (entity.getWormAngle() - entity.prevWormAngle) * partial) / 57.295776f * 0.5f;
        this.body.rotateZ(yawAmount);
    }
}
