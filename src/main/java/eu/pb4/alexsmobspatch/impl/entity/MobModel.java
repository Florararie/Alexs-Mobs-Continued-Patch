package eu.pb4.alexsmobspatch.impl.entity;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;

import java.util.ArrayList;
import java.util.List;

/**
 * A mod {@code AdvancedEntityModel} ported to the server: a part tree with the mod's own pivot,
 * rotation and animation helpers. The client model classes are not on the server, so each mob's
 * model is copied here and the same pose code runs against it once per tick.
 */
abstract class MobModel<T extends LivingEntity> {
    /** A stand-in for the mod's {@code AdvancedModelBox}: only the transforms and flags it uses. */
    static final class Part {
        final String geometry;
        float x;
        float y;
        float z;
        float xRot;
        float yRot;
        float zRot;
        final float baseX;
        final float baseY;
        final float baseZ;
        float baseXRot;
        float baseYRot;
        float baseZRot;
        float xScale = 1.0f;
        float yScale = 1.0f;
        float zScale = 1.0f;
        boolean scaleChildren;
        boolean showModel = true;
        final List<Part> children = new ArrayList<>();

        Part(String geometry, float x, float y, float z) {
            this.geometry = geometry;
            this.x = this.baseX = x;
            this.y = this.baseY = y;
            this.z = this.baseZ = z;
        }

        /** Sets the rest rotation, as the mod's {@code setRotationAngle} does in the constructor. */
        Part rotation(float xRot, float yRot, float zRot) {
            this.xRot = this.baseXRot = xRot;
            this.yRot = this.baseYRot = yRot;
            this.zRot = this.baseZRot = zRot;
            return this;
        }

        Part add(Part child) {
            this.children.add(child);
            return child;
        }

        void setScale(float sx, float sy, float sz) {
            this.xScale = sx;
            this.yScale = sy;
            this.zScale = sz;
        }

        void setShouldScaleChildren(boolean scaleChildren) {
            this.scaleChildren = scaleChildren;
        }

        void rotateX(float value) {
            this.xRot += value;
        }

        void rotateY(float value) {
            this.yRot += value;
        }

        void rotateZ(float value) {
            this.zRot += value;
        }

        /** Back to the rest pivot and rotation the mod's {@code resetToDefaultPose} restores. */
        void resetDefault() {
            this.x = this.baseX;
            this.y = this.baseY;
            this.z = this.baseZ;
            this.xRot = this.baseXRot;
            this.yRot = this.baseYRot;
            this.zRot = this.baseZRot;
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

    /** Receives each visible geometry part with its parent and own matrices. */
    interface Visitor {
        void visit(Part part, Matrix4f parentMatrix, Matrix4f matrix);
    }

    protected Part root;
    private final List<Part> allParts = new ArrayList<>();
    protected float movementScale = 1.0f;

    /** The model's pose for this tick, ported from the mod's own {@code setupAnim}. */
    void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                   float netHeadYaw, float headPitch) {
    }

    protected void init(Part root) {
        this.root = root;
        this.allParts.clear();
        collect(root, this.allParts);
        // Snapshot the rotations that were set while the model was built.
        for (var part : this.allParts) {
            part.resetDefault();
        }
        this.updateDefaultPose();
    }

    private static void collect(Part part, List<Part> out) {
        out.add(part);
        for (var child : part.children) {
            collect(child, out);
        }
    }

    protected void updateDefaultPose() {
        // The Part constructor and rotation() already hold the rest pose. Both fields are kept
        // final so a model cannot drift its rest pose between ticks.
    }

    protected final void resetToDefaultPose() {
        for (var part : this.allParts) {
            part.resetDefault();
        }
    }

    protected final List<Part> allParts() {
        return this.allParts;
    }

    /** Walks the tree from the root, handing each visible part with geometry its own matrix. */
    void render(Matrix4fStack stack, Visitor visitor) {
        render(this.root, stack, visitor);
    }

    private static void render(Part part, Matrix4fStack stack, Visitor visitor) {
        if (!part.showModel) {
            return;
        }
        stack.pushMatrix();
        Matrix4f parentMatrix = new Matrix4f(stack);
        part.apply(stack);
        if (part.geometry != null) {
            visitor.visit(part, parentMatrix, new Matrix4f(stack));
        }
        if (!part.scaleChildren
                && (part.xScale != 1.0f || part.yScale != 1.0f || part.zScale != 1.0f)) {
            stack.scale(1.0f / Math.max(part.xScale, 0.0001f),
                    1.0f / Math.max(part.yScale, 0.0001f),
                    1.0f / Math.max(part.zScale, 0.0001f));
        }
        for (var child : part.children) {
            render(child, stack, visitor);
        }
        stack.popMatrix();
    }

    protected static float rad(float degrees) {
        return (float) Math.toRadians(degrees);
    }

    protected final void faceTarget(float yaw, float pitch, float rotationDivisor, Part... boxes) {
        float actualDivisor = rotationDivisor * boxes.length;
        float yawAmount = yaw / (180.0f / (float) Math.PI) / actualDivisor;
        float pitchAmount = pitch / (180.0f / (float) Math.PI) / actualDivisor;
        for (var box : boxes) {
            box.rotateY(yawAmount);
            box.rotateX(pitchAmount);
        }
    }

    private float rotation(float speed, float degree, boolean invert, float offset, float weight,
                           float f, float f1) {
        float value = Mth.cos(f * (speed * this.movementScale) + offset)
                * (degree * this.movementScale) * f1 + weight * f1;
        return invert ? -value : value;
    }

    protected final void walk(Part part, float speed, float degree, boolean invert, float offset,
                              float weight, float f, float f1) {
        part.rotateX(this.rotation(speed, degree, invert, offset, weight, f, f1));
    }

    protected final void flap(Part part, float speed, float degree, boolean invert, float offset,
                              float weight, float f, float f1) {
        part.rotateZ(this.rotation(speed, degree, invert, offset, weight, f, f1));
    }

    protected final void swing(Part part, float speed, float degree, boolean invert, float offset,
                               float weight, float f, float f1) {
        part.rotateY(this.rotation(speed, degree, invert, offset, weight, f, f1));
    }

    protected final void bob(Part part, float speed, float degree, boolean bounce, float f, float f1) {
        float d = degree * this.movementScale;
        float s = speed * this.movementScale;
        float bob = (float) (Math.sin(f * s) * f1 * d - f1 * d);
        if (bounce) {
            bob = (float) -Math.abs(Math.sin(f * s) * f1 * d);
        }
        part.y += bob;
    }

    private float chainRotation(float speed, float degree, float swing, float swingAmount,
                                float offset, int index) {
        return Mth.cos(swing * (speed * this.movementScale) + offset * index) * swingAmount
                * (degree * this.movementScale);
    }

    private static float chainOffset(double rootOffset, int length) {
        return (float) ((rootOffset * Math.PI) / (2 * length));
    }

    protected final void chainSwing(Part[] boxes, float speed, float degree, double rootOffset,
                                    float swing, float swingAmount) {
        float offset = chainOffset(rootOffset, boxes.length);
        for (int i = 0; i < boxes.length; i++) {
            boxes[i].rotateY(this.chainRotation(speed, degree, swing, swingAmount, offset, i));
        }
    }

    protected final void chainWave(Part[] boxes, float speed, float degree, double rootOffset,
                                   float swing, float swingAmount) {
        float offset = chainOffset(rootOffset, boxes.length);
        for (int i = 0; i < boxes.length; i++) {
            boxes[i].rotateX(this.chainRotation(speed, degree, swing, swingAmount, offset, i));
        }
    }

    protected final void chainFlap(Part[] boxes, float speed, float degree, double rootOffset,
                                   float swing, float swingAmount) {
        float offset = chainOffset(rootOffset, boxes.length);
        for (int i = 0; i < boxes.length; i++) {
            boxes[i].rotateZ(this.chainRotation(speed, degree, swing, swingAmount, offset, i));
        }
    }

    protected final void progressRotationPrev(Part part, float progress, float rotX, float rotY,
                                              float rotZ, float divisor) {
        part.rotateX(progress * rotX / divisor);
        part.rotateY(progress * rotY / divisor);
        part.rotateZ(progress * rotZ / divisor);
    }

    protected final void progressRotation(Part part, float progress, float rotX, float rotY,
                                          float rotZ, float divisor) {
        part.rotateX(progress * (rotX - part.baseXRot) / divisor);
        part.rotateY(progress * (rotY - part.baseYRot) / divisor);
        part.rotateZ(progress * (rotZ - part.baseZRot) / divisor);
    }

    protected final void progressPositionPrev(Part part, float progress, float x, float y, float z,
                                              float divisor) {
        part.x += progress * x / divisor;
        part.y += progress * y / divisor;
        part.z += progress * z / divisor;
    }

    protected final void progressPosition(Part part, float progress, float x, float y, float z,
                                          float divisor) {
        part.x += progress * (x - part.baseX) / divisor;
        part.y += progress * (y - part.baseY) / divisor;
        part.z += progress * (z - part.baseZ) / divisor;
    }
}
