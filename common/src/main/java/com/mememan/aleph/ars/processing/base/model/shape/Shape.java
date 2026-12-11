package com.mememan.aleph.ars.processing.base.model.shape;

import org.joml.Vector3dc;

/**
 * Core {@code interface} representing a 3D "shape".
 * <br></br>
 * For all of Aleph's purposes, we'll be using the more generic definition of a shape simply being a partitioned
 * boundary in empty space, meaning that all shapes share the core axiom of containing a set of points through which
 * one can simply check whether a point falls within a shape's boundaries or not.
 * <br></br>
 * More "rigorously", a point is contained within a shape if the shape's characteristic function χₛ(p) returns 1 (which
 * here, we define as {@link #contains(double, double, double)} and its overloads).
 *
 * @implSpec Implementors need to ensure that their implementations are completely stateless, by convention.
 *
 * @since Aleph v1.0.0
 *
 * @see <a href="https://edukatesingapore.com/portfolio/what-is-a-shape-complete-guide-geometry-form-symmetry-2d-3d-design-vision-ai/">Edukate Singapore: What is a Shape? | The Complete Guide to Geometry, Form, Symmetry, 2D and 3D Shapes, Design, Vision and AI</a>
 * @see <a href="https://math.stackexchange.com/questions/1503772/is-there-a-rigorous-definition-of-a-line">Math StackExchange: Is There a Rigorous Definition of a Line?</a>
 */
@FunctionalInterface
public interface Shape {

    /**
     * Whether the 3D set of points passed-in are contained within this {@code Shape}.
     *
     * @param x The target point's position relative to the X axis of whatever space this check is
     *          being performed in.
     * @param y The target point's position relative to the Y axis of whatever space this check is
     *          being performed in.
     * @param z The target point's position relative to the Z axis of whatever space this check is
     *          being performed in.
     *
     * @return Whether the point expressed in terms of the 3 coordinates passed-in is contained
     * within this {@code Shape}.
     */
    boolean contains(double x, double y, double z);

    /**
     * Overloaded variant of {@link #contains(double, double, double)} that takes a {@link Vector3dc} in
     * for convenience.
     *
     * @param pointInSpace The {@link Vector3dc} representing the target point in 3D space to check for the
     *                     containment of within this {@code Shape}.
     *
     * @return Whether the point expressed in terms of {@code pointInSpace} passed-in is contained within
     * this {@code Shape}.
     */
    default boolean contains(Vector3dc pointInSpace) {
        return contains(pointInSpace.x(), pointInSpace.y(), pointInSpace.z());
    }
}
