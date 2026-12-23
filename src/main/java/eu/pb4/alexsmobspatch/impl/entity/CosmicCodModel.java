package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCosmicCod;
import net.minecraft.util.Mth;

import java.util.List;

/** The mod's {@code ModelCosmicCod} on the server: the same seven parts and swimming pose. */
final class CosmicCodModel extends MobModel<EntityCosmicCod> {
    static final MobGeometry GEOMETRY = new MobGeometry(32, 32, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-1, -1, -5, 2, 3, 8, 0, 0),
                    MobGeometry.box(0, -3, -2, 0, 2, 5, 15, 15)),
            "left_fin", List.of(MobGeometry.box(0, 0, -1, 0, 2, 2, 0, 12)),
            "right_fin", List.of(MobGeometry.box(0, 0, -1, 0, 2, 2, 0, 12, true)),
            "mouth", List.of(MobGeometry.box(-1, -2, -1, 2, 2, 1, 0, 0)),
            "tail", List.of(MobGeometry.box(-0.5f, -1, 0, 1, 2, 6, 15, 6)),
            "tail_tip", List.of(MobGeometry.box(0, -3, -1, 0, 5, 7, 0, 12))
    ));

    final Part root;
    final Part body;
    final Part left_fin;
    final Part right_fin;
    final Part mouth;
    final Part tail;
    final Part tail_tip;

    CosmicCodModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -2.0f, -2.0f));
        this.left_fin = this.body.add(new Part("left_fin", 1.0f, 2.0f, 0.0f)
                .rotation(0.0f, 0.0f, -0.829f));
        this.right_fin = this.body.add(new Part("right_fin", -1.0f, 2.0f, 0.0f)
                .rotation(0.0f, 0.0f, 0.829f));
        this.mouth = this.body.add(new Part("mouth", 0.0f, 1.0f, -5.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, 0.0f, 3.0f));
        this.tail_tip = this.tail.add(new Part("tail_tip", 0.0f, 0.0f, 6.0f));
        this.init(this.root);
    }

    void setupAnim(EntityCosmicCod entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.14f;
        float idleDegree = 0.25f;
        float swimSpeed = 0.8f;
        float swimDegree = 0.5f;
        float partialTick = ageInTicks - entity.tickCount;
        float pitch = rad(Mth.rotLerp(partialTick, entity.prevFishPitch, entity.getFishPitch()));
        this.swing(this.tail, idleSpeed, idleDegree, true, 1f, 0f, ageInTicks, 1);
        this.flap(this.left_fin, idleSpeed, idleDegree, true, 3f, 0f, ageInTicks, 1);
        this.flap(this.right_fin, idleSpeed, idleDegree, false, 3f, 0f, ageInTicks, 1);
        this.bob(this.body, idleSpeed, idleDegree * 4f, false, ageInTicks, 1f);
        this.swing(this.tail, swimSpeed, swimDegree, true, 2f, 0f, limbSwing, limbSwingAmount);
        this.swing(this.tail_tip, swimSpeed, swimDegree * 0.5f, true, 2.5f, 0f, limbSwing, limbSwingAmount);
        this.flap(this.left_fin, swimSpeed, swimDegree, true, 1f, 0.3f, limbSwing, limbSwingAmount);
        this.flap(this.right_fin, swimSpeed, swimDegree, false, 1f, 0.3f, limbSwing, limbSwingAmount);
        this.root.rotateX(pitch);
    }
}
