package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMurmur;
import net.minecraft.util.Mth;

import java.util.List;

/** Port of the murmur body model. */
final class MurmurBodyModel extends MobModel<EntityMurmur> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-7.0f, -13.0f, -5.0f, 14.0f, 14.0f, 10.0f, 0, 0),
                    MobGeometry.box(-7.0f, 1.0f, -5.0f, 14.0f, 13.0f, 10.0f, 72, 20)),
            "arms", List.of(
                    MobGeometry.box(-9.0f, -2.5f, -8.0f, 18.0f, 5.0f, 10.0f, 0, 25))));

    private final Part body;
    private final Part arms;

    MurmurBodyModel() {
        Part root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -14.0f, 0.0f));
        arms = body.add(new Part("arms", 0.0f, -8.5f, -1.0f).rotation(0.4363f, 0.0f, 0.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityMurmur entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float walkSpeed = 0.9f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        this.body.y -= Math.abs(Mth.sin(0.9f * limbSwing) * limbSwingAmount * 4.0f);
        this.walk(this.arms, walkSpeed * 2.0f, walkDegree * 0.3f, false, -1.0f, 0.15f,
                limbSwing, limbSwingAmount);
        this.swing(this.arms, walkSpeed, walkDegree * 0.3f, false, -3.0f, 0.0f,
                limbSwing, limbSwingAmount);
        this.progressRotationPrev(this.body, limbSwingAmount, rad(15.0f), 0.0f, 0.0f, 1.0f);
        this.progressPositionPrev(this.body, limbSwingAmount, 0.0f, 2.0f, 4.0f, 1.0f);
        this.walk(this.arms, idleSpeed, idleDegree, false, -1.0f, 0.15f, ageInTicks, 1.0f);
    }
}
