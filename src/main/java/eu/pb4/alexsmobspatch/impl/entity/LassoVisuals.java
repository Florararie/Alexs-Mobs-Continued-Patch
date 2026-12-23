package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.util.VineLassoUtil;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/**
 * The vine the mod threads from a lassoed mob back to the player holding the lasso.
 *
 * <p>This is not part of the lasso entity: the moment the lasso catches something the mod discards
 * the thrown entity and tags the mob instead, and its client draws a vine from that mob to the
 * thrower for as long as the tag lasts. A vanilla client has no tag and no vine, so the mob simply
 * follows its owner with nothing linking the two. The rope here is that link.
 */
public final class LassoVisuals {
    private LassoVisuals() {
    }

    /** Called from the mod's own lasso tick, which is every tick a mob is lassoed. */
    public static void tick(LivingEntity lassoed) {
        if (!(lassoed.level() instanceof ServerLevel)) {
            return;
        }

        var owner = VineLassoUtil.getLassoedTo(lassoed);
        if (!(owner instanceof LivingEntity living) || living == lassoed) {
            RopeVisuals.remove(lassoed);
            return;
        }

        // The mod draws the vine from a point beside the mob's head to the thrower's hand, with
        // the side offset taken from the thrower's main arm.
        RopeVisuals.update(lassoed, "vine_rope", headOf(lassoed, living),
                living.getRopeHoldPosition(1.0f),
                () -> VineLassoUtil.hasLassoData(lassoed));
    }

    /** The mod's rope anchor on a mob: eye height, 0.1 blocks forward and 0.05 to one side. */
    private static Vec3 headOf(LivingEntity mob, LivingEntity holder) {
        double angle = mob.yBodyRot * Mth.DEG_TO_RAD + Math.PI / 2.0;
        // The mod passes `getMainArm() == LEFT` to its own renderer for a lassoed mob.
        double side = holder.getMainArm() == HumanoidArm.LEFT ? -0.05 : 0.05;
        double forward = 0.1;
        double x = Math.cos(angle) * forward + Math.sin(angle) * side;
        double z = Math.sin(angle) * forward - Math.cos(angle) * side;
        return new Vec3(mob.getX() + x, mob.getY() + mob.getEyeHeight(), mob.getZ() + z);
    }
}
