package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityVoidWorm;
import net.minecraft.util.Mth;

import java.util.List;

/** Port of the void worm head model and jaw animation. */
final class VoidWormHeadModel extends MobModel<EntityVoidWorm> {
    static final MobGeometry GEOMETRY = new MobGeometry(256, 256, MobGeometry.map(
            "neck", List.of(
                    MobGeometry.box(-10.0f, -10.0f, -28.0f, 20.0f, 20.0f, 28.0f, 0, 53)),
            "topfrills_left", List.of(
                    MobGeometry.box(0.0f, -9.0f, -7.0f, 0.0f, 9.0f, 26.0f, 71, 76)),
            "topfrills_right", List.of(
                    MobGeometry.box(0.0f, -9.0f, -7.0f, 0.0f, 9.0f, 26.0f, 71, 76, true)),
            "bottomfrills_left", List.of(
                    MobGeometry.box(0.0f, -9.0f, -7.0f, 0.0f, 9.0f, 26.0f, 71, 76)),
            "bottomfrills_right", List.of(
                    MobGeometry.box(0.0f, -9.0f, -7.0f, 0.0f, 9.0f, 26.0f, 71, 76, true)),
            "head", List.of(
                    MobGeometry.box(-17.0f, -17.0f, -18.0f, 34.0f, 34.0f, 18.0f, 0, 0),
                    MobGeometry.box(17.0f, -5.0f, -14.0f, 2.0f, 10.0f, 10.0f, 25, 102),
                    MobGeometry.box(-19.0f, -5.0f, -14.0f, 2.0f, 10.0f, 10.0f, 0, 102)),
            "eye_bottom_r1", List.of(
                    MobGeometry.box(-1.0f, -5.0f, -5.0f, 2.0f, 10.0f, 10.0f, 0, 53)),
            "eye_top_r1", List.of(
                    MobGeometry.box(-1.0f, -5.0f, -5.0f, 2.0f, 10.0f, 10.0f, 69, 54)),
            "topjaw", List.of(
                    MobGeometry.box(-5.0f, -10.0f, -16.0f, 10.0f, 10.0f, 16.0f, 98, 64)),
            "bottomjaw", List.of(
                    MobGeometry.box(-5.0f, 0.0f, -16.0f, 10.0f, 10.0f, 16.0f, -0.1f, 89, 37,
                            false))));

    private final Part root;
    private final Part neck;
    private final Part topJaw;
    private final Part bottomJaw;

    VoidWormHeadModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        neck = root.add(new Part("neck", 0.0f, -10.0f, 20.0f));
        for (var frill : new String[]{"topfrills_left", "topfrills_right",
                "bottomfrills_left", "bottomfrills_right"}) {
            boolean left = frill.endsWith("_left");
            boolean top = frill.startsWith("top");
            float x = left ? 10.0f : -10.0f;
            float y = top ? -10.0f : 10.0f;
            float zRot = top ? (left ? 0.7854f : -0.7854f)
                    : (left ? 2.3562f : -2.3562f);
            neck.add(new Part(frill, x, y, -20.0f).rotation(0.0f, 0.0f, zRot));
        }
        Part head = neck.add(new Part("head", 0.0f, 0.0f, -28.0f));
        head.add(new Part("eye_bottom_r1", 0.0f, 18.0f, -9.0f)
                .rotation(0.0f, 0.0f, 1.5708f));
        head.add(new Part("eye_top_r1", 0.0f, -18.0f, -9.0f)
                .rotation(0.0f, 0.0f, 1.5708f));
        topJaw = head.add(new Part("topjaw", 0.0f, 3.0f, -18.0f));
        bottomJaw = head.add(new Part("bottomjaw", 0.0f, -3.0f, -17.9f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityVoidWorm entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        this.root.rotateX(headPitch * Mth.DEG_TO_RAD);
        this.root.y += -3.0f - Mth.clamp(headPitch * -0.125f, -10.0f, 10.0f) * 0.3f;
        this.root.z += -15.0f + limbSwingAmount * 10.0f;
        float partial = ageInTicks - entity.tickCount;
        float yawAmount = (entity.prevWormAngle
                + (entity.getWormAngle() - entity.prevWormAngle) * partial) / 57.295776f * 0.5f;
        this.neck.rotateZ(yawAmount);
        float jawProgress = entity.prevJawProgress
                + (entity.jawProgress - entity.prevJawProgress) * partial;
        this.progressRotationPrev(this.bottomJaw, jawProgress, rad(60.0f), 0.0f, 0.0f, 5.0f);
        this.progressRotationPrev(this.topJaw, jawProgress, rad(-60.0f), 0.0f, 0.0f, 5.0f);
        this.progressPositionPrev(this.bottomJaw, jawProgress, 0.0f, 2.0f, -5.0f, 5.0f);
        this.progressPositionPrev(this.topJaw, jawProgress, 0.0f, -2.0f, -5.0f, 5.0f);
    }
}
