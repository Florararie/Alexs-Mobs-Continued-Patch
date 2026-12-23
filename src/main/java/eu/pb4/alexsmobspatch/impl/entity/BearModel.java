package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.citadel.animation.Animation;
import com.github.alexthe666.alexsmobs.citadel.animation.IAnimatedEntity;
import com.github.alexthe666.alexsmobs.entity.EntityGrizzlyBear;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * The mod's {@code ModelGrizzlyBear}, running on the server.
 *
 * <p>A display cannot run the mod's client model, so its part tree and its pose code are copied
 * here: the same pivots, the same walk and eat sway, the same sit and stand transitions and the
 * same keyframe animator for maul, swipe and sniff. The holder calls {@link #setupAnim} every tick
 * with the values the client renderer would pass, walks the tree and sends each part's matrix to
 * its display. The model pixels are the mod's own (Y down, feet at 24), which the holder's entity
 * transform flips like the vanilla renderer does.
 */
final class BearModel {
    /** Stand-in for the mod's advanced box: only what the bear's pose code reads and writes. */
    static final class Part {
        final String geometry;
        final float x0;
        final float y0;
        final float z0;
        float x;
        float y;
        float z;
        float xRot;
        float yRot;
        float zRot;
        float xScale = 1.0f;
        float yScale = 1.0f;
        float zScale = 1.0f;
        boolean scaleChildren;
        final List<Part> children = new ArrayList<>();

        Part(String geometry, float x, float y, float z) {
            this.geometry = geometry;
            this.x0 = this.x = x;
            this.y0 = this.y = y;
            this.z0 = this.z = z;
        }

        Part add(Part child) {
            this.children.add(child);
            return child;
        }

        void setScale(float scaleX, float scaleY, float scaleZ) {
            this.xScale = scaleX;
            this.yScale = scaleY;
            this.zScale = scaleZ;
        }

        /** Back to the pivot and zero rotation the mod's {@code resetToDefaultPose} restores. */
        void reset() {
            this.x = this.x0;
            this.y = this.y0;
            this.z = this.z0;
            this.xRot = 0.0f;
            this.yRot = 0.0f;
            this.zRot = 0.0f;
            this.xScale = 1.0f;
            this.yScale = 1.0f;
            this.zScale = 1.0f;
        }

        /** The mod's {@code translateAndRotate}: pivot, Z then Y then X rotation, then scale. */
        void apply(Matrix4fStack stack) {
            stack.translate(this.x / 16.0f, this.y / 16.0f, this.z / 16.0f);
            if (this.xRot != 0.0f || this.yRot != 0.0f || this.zRot != 0.0f) {
                stack.rotate(new Quaternionf().rotationZYX(this.zRot, this.yRot, this.xRot));
            }
            if (this.xScale != 1.0f || this.yScale != 1.0f || this.zScale != 1.0f) {
                stack.scale(this.xScale, this.yScale, this.zScale);
            }
        }
    }

    /** Receives each part with geometry and the matrix its boxes are drawn in. */
    interface Visitor {
        void visit(Part part, Matrix4f matrix);
    }

    final Part root;
    final Part body;
    final Part midbody;
    final Part head;
    final Part snout;
    final Part leftEar;
    final Part rightEar;
    final Part leftLeg;
    final Part rightLeg;
    final Part leftArm;
    final Part rightArm;
    final Part hat;
    final Part microphone;

    private final List<Part> parts;
    private final Animator animator = new Animator();

    BearModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -19.0f, 6.0f));
        this.midbody = this.body.add(new Part("midbody", 0.0f, 0.5f, -4.0f));
        this.head = this.body.add(new Part("head", 0.0f, -0.8f, -21.0f));
        this.snout = this.head.add(new Part("snout", 0.0f, 0.0f, -6.0f));
        this.leftEar = this.head.add(new Part("left_ear", 3.5f, -5.0f, -3.0f));
        this.rightEar = this.head.add(new Part("right_ear", -3.5f, -5.0f, -3.0f));
        this.leftLeg = this.body.add(new Part("left_leg", 3.8f, 8.0f, 4.0f));
        this.rightLeg = this.body.add(new Part("right_leg", -3.8f, 8.0f, 4.0f));
        this.leftArm = this.body.add(new Part("left_arm", 4.5f, 4.0f, -13.0f));
        this.rightArm = this.body.add(new Part("right_arm", -4.5f, 4.0f, -13.0f));
        this.hat = this.head.add(new Part("hat", 0.0f, -5.0f, -4.0f));
        this.microphone = this.rightArm.add(new Part("microphone", 0.0f, 13.0f, -3.0f));

        this.parts = new ArrayList<>();
        collect(this.root, this.parts);
    }

    private static void collect(Part part, List<Part> out) {
        out.add(part);
        for (var child : part.children) {
            collect(child, out);
        }
    }

    /** The parts that own geometry, in the mod's own creation order. */
    List<Part> geometryParts() {
        var result = new ArrayList<Part>();
        for (var part : this.parts) {
            if (part.geometry != null) {
                result.add(part);
            }
        }
        return result;
    }

    /** Walks the tree from the root, handing each part with geometry its own matrix. */
    void render(Matrix4fStack stack, Visitor visitor) {
        render(this.root, stack, visitor);
    }

    private static void render(Part part, Matrix4fStack stack, Visitor visitor) {
        stack.pushMatrix();
        part.apply(stack);
        if (part.geometry != null) {
            visitor.visit(part, new Matrix4f(stack));
        }
        if (!part.scaleChildren
                && (part.xScale != 1.0f || part.yScale != 1.0f || part.zScale != 1.0f)) {
            // The mod scales its own boxes after the pivot but takes that scale back out for the
            // children unless the part was told to scale them (the head is the one that does).
            stack.scale(1.0f / Math.max(part.xScale, 0.0001f),
                    1.0f / Math.max(part.yScale, 0.0001f),
                    1.0f / Math.max(part.zScale, 0.0001f));
        }
        for (var child : part.children) {
            render(child, stack, visitor);
        }
        stack.popMatrix();
    }

    /**
     * Applies one transformation of the mod's own animation layer, in the same order the layer
     * renders it: root, midbody, body, right arm. Used for the held item, which the mod's
     * {@code LayerGrizzlyItem} places through that chain.
     */
    void applyToHand(Matrix4fStack stack) {
        this.root.apply(stack);
        this.midbody.apply(stack);
        this.body.apply(stack);
        this.rightArm.apply(stack);
    }

    void resetPose() {
        for (var part : this.parts) {
            part.reset();
        }
    }

    /**
     * The mod's {@code setupAnim}. The values are the ones the client's render state would hold
     * at the end of the tick the display interpolates from.
     */
    void setupAnim(EntityGrizzlyBear bear, float limbSwing, float limbSwingAmount, float ageInTicks,
                   float netHeadYaw, float headPitch, float sitProgress, float standProgress) {
        this.resetPose();
        this.head.scaleChildren = true;
        animate(bear);

        float walkSpeed = 0.7f;
        float walkDegree = 0.7f;
        float eatSpeed = 0.8f;
        float eatDegree = 0.3f;
        progressRotationPrev(this.body, sitProgress, rad(-80), 0, 0, 10f);
        progressRotationPrev(this.head, sitProgress, rad(80), 0, 0, 10f);
        progressPositionPrev(this.body, sitProgress, 0, 10, 0, 10f);
        progressRotationPrev(this.leftLeg, sitProgress, 0, rad(10), rad(-30), 10f);
        progressRotationPrev(this.rightLeg, sitProgress, 0, rad(-10), rad(30), 10f);
        progressRotationPrev(this.leftArm, sitProgress, rad(25), rad(10), 0, 10f);
        progressRotationPrev(this.rightArm, sitProgress, rad(25), rad(-10), 0, 10f);
        progressPositionPrev(this.head, sitProgress, 0, 4, -1, 10f);
        if (Math.max(standProgress, sitProgress) > 5.0f) {
            this.head.zRot += netHeadYaw * Mth.DEG_TO_RAD;
        } else {
            this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        }
        this.head.xRot += headPitch * Mth.DEG_TO_RAD;
        if (bear.isFreddy()) {
            if (standProgress > 0.0f) {
                walk(this.rightArm, walkSpeed, walkDegree, false, 0f, 0f, limbSwing, limbSwingAmount);
                walk(this.leftArm, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, limbSwingAmount);
            }
            this.head.setScale(1.2f, 1.2f, 1.2f);
            this.snout.setScale(1.4f, 1.0f, 1.0f);
            progressPositionPrev(this.snout, 10f, 0, 0, 2, 10f);
            progressPositionPrev(this.head, standProgress, 0, -0.5f, -3, 10f);
            progressPositionPrev(this.body, standProgress, 0, 0, -5, 10f);
            progressRotationPrev(this.body, standProgress, rad(-90), 0, 0, 10f);
            progressRotationPrev(this.head, standProgress, rad(90), 0, 0, 10f);
            progressRotationPrev(this.leftArm, standProgress, rad(80), rad(15), 0, 10f);
            progressRotationPrev(this.rightArm, standProgress, rad(80), rad(-15), 0, 10f);
            progressPositionPrev(this.leftArm, standProgress, 2, 0, 0, 10f);
            progressPositionPrev(this.rightArm, standProgress, -2, 0, 0, 10f);
            progressRotationPrev(this.leftLeg, standProgress, rad(90), 0, 0, 10f);
            progressRotationPrev(this.rightLeg, standProgress, rad(90), 0, 0, 10f);
            progressPositionPrev(this.leftLeg, standProgress, 0, -4, 4, 10f);
            progressPositionPrev(this.rightLeg, standProgress, 0, -4, 4, 10f);
        } else {
            this.head.setScale(1.0f, 1.0f, 1.0f);
            this.snout.setScale(1.0f, 1.0f, 1.0f);
            progressRotationPrev(this.leftLeg, standProgress, rad(80), 0, 0, 10f);
            progressRotationPrev(this.rightLeg, standProgress, rad(80), 0, 0, 10f);
            progressPositionPrev(this.leftLeg, standProgress, 0, -4, 4, 10f);
            progressPositionPrev(this.rightLeg, standProgress, 0, -4, 4, 10f);
            progressPositionPrev(this.head, standProgress, 0, 0, 2, 10f);
            progressPositionPrev(this.body, standProgress, 0, -1, -5, 10f);
            progressPositionPrev(this.head, standProgress, 0, 1, -3, 10f);
            progressRotationPrev(this.body, standProgress, rad(-80), 0, 0, 10f);
            progressRotationPrev(this.head, standProgress, rad(80), 0, 0, 10f);
            progressRotationPrev(this.leftArm, standProgress, rad(35), rad(-10), 0, 10f);
            progressRotationPrev(this.rightArm, standProgress, rad(35), rad(10), 0, 10f);
        }
        walk(this.leftLeg, walkSpeed, walkDegree, false, 0f, 0f, limbSwing, limbSwingAmount);
        bob(this.leftLeg, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        walk(this.rightLeg, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, limbSwingAmount);
        // The mod's own pose code bobs the left leg a second time.
        bob(this.leftLeg, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        if (standProgress == 0.0f && sitProgress == 0.0f) {
            walk(this.rightArm, walkSpeed, walkDegree, false, 0f, 0f, limbSwing, limbSwingAmount);
            walk(this.leftArm, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, limbSwingAmount);
            flap(this.midbody, walkSpeed, walkDegree * 0.2f, false, 1f, 0, limbSwing, limbSwingAmount);
            flap(this.body, walkSpeed, walkDegree * 0.2f, false, 2f, 0, limbSwing, limbSwingAmount);
        } else {
            walk(this.rightArm, walkSpeed, walkDegree * 0.1f, false, 0f, 0f, limbSwing, limbSwingAmount);
            walk(this.leftArm, walkSpeed, walkDegree * 0.1f, true, 0f, 0f, limbSwing, limbSwingAmount);
            if (bear.isEating()) {
                walk(this.rightArm, eatSpeed, eatDegree, true, 1f, 0.6f, ageInTicks, 1);
                walk(this.leftArm, eatSpeed, eatDegree, true, 1f, 0.6f, ageInTicks, 1);
                walk(this.body, eatSpeed, eatDegree * 0.1f, true, 2f, 0.1f, ageInTicks, 1);
                walk(this.head, eatSpeed, eatDegree * 0.3f, false, 1f, 0.3f, ageInTicks, 1);
            }
        }
        flap(this.head, walkSpeed, walkDegree * -0.1f, false, 2f, 0, limbSwing, limbSwingAmount);
        bob(this.body, walkSpeed, walkDegree, true, limbSwing, limbSwingAmount);
        if (bear.isBaby()) {
            // The mod's renderToBuffer enlarges the head after setupAnim has run.
            this.head.setScale(1.75f, 1.75f, 1.75f);
        }
    }

    /** The mod's {@code animate}: the keyframed attacks and the sniff. */
    private void animate(IAnimatedEntity entity) {
        this.resetPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityGrizzlyBear.ANIMATION_MAUL);
        this.animator.startKeyframe(4);
        this.animator.rotate(this.body, rad(6f), 0, 0);
        this.animator.rotate(this.leftArm, rad(70f), 0, 0);
        this.animator.rotate(this.rightArm, rad(-25f), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.body, rad(2f), 0, 0);
        this.animator.rotate(this.leftArm, rad(-25f), 0, 0);
        this.animator.rotate(this.rightArm, rad(70f), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.body, rad(6f), 0, 0);
        this.animator.rotate(this.leftArm, rad(70f), 0, 0);
        this.animator.rotate(this.rightArm, rad(-25f), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.body, rad(2f), 0, 0);
        this.animator.rotate(this.leftArm, rad(-25f), 0, 0);
        this.animator.rotate(this.rightArm, rad(70f), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(4);
        this.animator.endKeyframe();

        this.animator.setAnimation(EntityGrizzlyBear.ANIMATION_SWIPE_R);
        this.animator.startKeyframe(7);
        this.animator.rotate(this.body, 0, rad(20f), 0);
        this.animator.rotate(this.midbody, 0, rad(10f), 0);
        this.animator.rotate(this.head, 0, 0, rad(10f));
        this.animator.rotate(this.leftArm, rad(65f), 0, rad(-100f));
        this.animator.rotate(this.rightArm, rad(-15f), 0, rad(10f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, 0, rad(-30f), 0);
        this.animator.rotate(this.midbody, 0, rad(-15f), 0);
        this.animator.rotate(this.head, 0, 0, rad(0f));
        this.animator.rotate(this.leftArm, rad(20f), 0, rad(80f));
        this.animator.rotate(this.rightArm, rad(-15f), 0, rad(20f));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);

        this.animator.setAnimation(EntityGrizzlyBear.ANIMATION_SWIPE_L);
        this.animator.startKeyframe(7);
        this.animator.rotate(this.body, 0, rad(-20f), 0);
        this.animator.rotate(this.midbody, 0, rad(-10f), 0);
        this.animator.rotate(this.head, 0, 0, rad(-10f));
        this.animator.rotate(this.rightArm, rad(65f), 0, rad(100f));
        this.animator.rotate(this.leftArm, rad(-15f), 0, rad(-10f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, 0, rad(30f), 0);
        this.animator.rotate(this.midbody, 0, rad(15f), 0);
        this.animator.rotate(this.head, 0, 0, rad(0f));
        this.animator.rotate(this.rightArm, rad(-20f), 0, rad(-80f));
        this.animator.rotate(this.leftArm, rad(15f), 0, rad(-20f));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);

        this.animator.setAnimation(EntityGrizzlyBear.ANIMATION_SNIFF);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(20), rad(3), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(-10), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(20), rad(-3), 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);
        this.animator.endKeyframe();
    }

    /** The mod's {@code Maths.rad}. */
    private static float rad(float degrees) {
        return (float) Math.toRadians(degrees);
    }

    private static void progressRotationPrev(Part part, float progress, float rotX, float rotY,
                                             float rotZ, float divisor) {
        part.xRot += progress * rotX / divisor;
        part.yRot += progress * rotY / divisor;
        part.zRot += progress * rotZ / divisor;
    }

    private static void progressPositionPrev(Part part, float progress, float x, float y, float z,
                                             float divisor) {
        part.x += progress * x / divisor;
        part.y += progress * y / divisor;
        part.z += progress * z / divisor;
    }

    private static float rotation(float speed, float degree, boolean invert, float offset,
                                  float weight, float f, float f1) {
        float value = Mth.cos(f * speed + offset) * degree * f1 + weight * f1;
        return invert ? -value : value;
    }

    private static void walk(Part part, float speed, float degree, boolean invert, float offset,
                             float weight, float f, float f1) {
        part.xRot += rotation(speed, degree, invert, offset, weight, f, f1);
    }

    private static void flap(Part part, float speed, float degree, boolean invert, float offset,
                             float weight, float f, float f1) {
        part.zRot += rotation(speed, degree, invert, offset, weight, f, f1);
    }

    private static void bob(Part part, float speed, float degree, boolean bounce, float f, float f1) {
        float bob = (float) (Math.sin(f * speed) * f1 * degree - f1 * degree);
        if (bounce) {
            bob = (float) -Math.abs(Math.sin(f * speed) * f1 * degree);
        }
        part.y += bob;
    }

    /** One box's rotation in a keyframe. */
    private static final class Keyframe {
        float rotX;
        float rotY;
        float rotZ;

        void rotate(float x, float y, float z) {
            this.rotX += x;
            this.rotY += y;
            this.rotZ += z;
        }
    }

    /**
     * The mod's {@code ModelAnimator}: keyframes over the part list, interpolated with the tick's
     * animation state. The frame time is one (the end of the tick) because that is the pose the
     * display's one-tick interpolation is moving towards.
     */
    private static final class Animator {
        private int tempTick;
        private int prevTempTick;
        private boolean correctAnimation;
        private IAnimatedEntity entity;
        private final Map<Part, Keyframe> current = new IdentityHashMap<>();
        private final Map<Part, Keyframe> previous = new IdentityHashMap<>();

        void update(IAnimatedEntity entity) {
            this.tempTick = 0;
            this.prevTempTick = 0;
            this.correctAnimation = false;
            this.entity = entity;
            this.current.clear();
            this.previous.clear();
        }

        void setAnimation(Animation animation) {
            this.tempTick = 0;
            this.prevTempTick = 0;
            this.correctAnimation = this.entity.getAnimation() == animation;
        }

        void startKeyframe(int duration) {
            if (!this.correctAnimation) {
                return;
            }
            this.prevTempTick = this.tempTick;
            this.tempTick += duration;
        }

        void resetKeyframe(int duration) {
            this.startKeyframe(duration);
            this.endKeyframe();
        }

        void rotate(Part part, float x, float y, float z) {
            if (!this.correctAnimation) {
                return;
            }
            this.current.computeIfAbsent(part, p -> new Keyframe()).rotate(x, y, z);
        }

        void endKeyframe() {
            if (!this.correctAnimation) {
                return;
            }
            int animationTick = this.entity.getAnimationTick();
            if (animationTick >= this.prevTempTick && animationTick < this.tempTick) {
                float tick = (animationTick - this.prevTempTick + 1.0f)
                        / (this.tempTick - this.prevTempTick);
                float inc = Mth.sin((float) (tick * Math.PI / 2.0));
                float dec = 1.0f - inc;
                apply(this.previous, dec);
                apply(this.current, inc);
            }
            this.previous.clear();
            this.previous.putAll(this.current);
            this.current.clear();
        }

        private static void apply(Map<Part, Keyframe> keyframes, float factor) {
            for (var entry : keyframes.entrySet()) {
                var part = entry.getKey();
                var frame = entry.getValue();
                part.xRot += factor * frame.rotX;
                part.yRot += factor * frame.rotY;
                part.zRot += factor * frame.rotZ;
            }
        }
    }
}
