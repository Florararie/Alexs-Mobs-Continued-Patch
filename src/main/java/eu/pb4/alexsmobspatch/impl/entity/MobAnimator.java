package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.citadel.animation.Animation;
import com.github.alexthe666.alexsmobs.citadel.animation.IAnimatedEntity;
import net.minecraft.util.Mth;

import java.util.IdentityHashMap;
import java.util.Map;

/**
 * The mod's {@code ModelAnimator} for {@link MobModel.Part}s: keyframed rotations and moves,
 * interpolated with the entity's animation tick. The frame time is one (the end of the tick),
 * which is the pose a display's one-tick interpolation moves towards.
 */
final class MobAnimator {
    private static final class Keyframe {
        float rotX;
        float rotY;
        float rotZ;
        float offX;
        float offY;
        float offZ;

        void rotate(float x, float y, float z) {
            this.rotX += x;
            this.rotY += y;
            this.rotZ += z;
        }

        void move(float x, float y, float z) {
            this.offX += x;
            this.offY += y;
            this.offZ += z;
        }
    }

    private int tempTick;
    private int prevTempTick;
    private boolean correctAnimation;
    private IAnimatedEntity entity;
    private final Map<MobModel.Part, Keyframe> current = new IdentityHashMap<>();
    private final Map<MobModel.Part, Keyframe> previous = new IdentityHashMap<>();

    void update(IAnimatedEntity entity) {
        this.tempTick = 0;
        this.prevTempTick = 0;
        this.correctAnimation = false;
        this.entity = entity;
        this.current.clear();
        this.previous.clear();
    }

    boolean setAnimation(Animation animation) {
        this.tempTick = 0;
        this.prevTempTick = 0;
        this.correctAnimation = this.entity.getAnimation() == animation;
        return this.correctAnimation;
    }

    void startKeyframe(int duration) {
        if (!this.correctAnimation) {
            return;
        }
        this.prevTempTick = this.tempTick;
        this.tempTick += duration;
    }

    void setStaticKeyframe(int duration) {
        this.startKeyframe(duration);
        this.endKeyframe(true);
    }

    void resetKeyframe(int duration) {
        this.startKeyframe(duration);
        this.endKeyframe(false);
    }

    void rotate(MobModel.Part part, float x, float y, float z) {
        if (!this.correctAnimation) {
            return;
        }
        this.current.computeIfAbsent(part, p -> new Keyframe()).rotate(x, y, z);
    }

    void move(MobModel.Part part, float x, float y, float z) {
        if (!this.correctAnimation) {
            return;
        }
        this.current.computeIfAbsent(part, p -> new Keyframe()).move(x, y, z);
    }

    void endKeyframe() {
        this.endKeyframe(false);
    }

    private void endKeyframe(boolean stationary) {
        if (!this.correctAnimation) {
            return;
        }
        int animationTick = this.entity.getAnimationTick();
        if (animationTick >= this.prevTempTick && animationTick < this.tempTick) {
            if (stationary) {
                for (var entry : this.previous.entrySet()) {
                    apply(entry.getKey(), entry.getValue(), 1.0f);
                }
            } else {
                float tick = (animationTick - this.prevTempTick + 1.0f)
                        / (this.tempTick - this.prevTempTick);
                float inc = Mth.sin((float) (tick * Math.PI / 2.0));
                float dec = 1.0f - inc;
                for (var entry : this.previous.entrySet()) {
                    apply(entry.getKey(), entry.getValue(), dec);
                }
                for (var entry : this.current.entrySet()) {
                    apply(entry.getKey(), entry.getValue(), inc);
                }
            }
        }
        if (!stationary) {
            this.previous.clear();
            this.previous.putAll(this.current);
            this.current.clear();
        }
    }

    private static void apply(MobModel.Part part, Keyframe frame, float factor) {
        part.rotateX(factor * frame.rotX);
        part.rotateY(factor * frame.rotY);
        part.rotateZ(factor * frame.rotZ);
        part.x += factor * frame.offX;
        part.y += factor * frame.offY;
        part.z += factor * frame.offZ;
    }
}
