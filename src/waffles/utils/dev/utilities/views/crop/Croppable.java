package waffles.utils.dev.utilities.views.crop;

import waffles.utils.alg.lin.measure.vector.Vector;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;

/**
 * A {@code Croppable} can be cropped in a {@code HyperCuboid}.
 *
 * @author Waffles
 * @since Apr 15, 2026
 * @version 1.1
 */
public interface Croppable
{
	/**
	 * Returns the region of the {@code Croppable}.
	 * 
	 * @return  a cuboid region
	 * 
	 * 
	 * @see HyperCuboid
	 */
	public abstract HyperCuboid Region();
	
	/**
	 * Crops the {@code Croppable} to a {@code HyperCuboid}.
	 * 
	 * @param c  a cuboid region
	 * 
	 * 
	 * @see HyperCuboid
	 */
	public abstract void cropTo(HyperCuboid c);

	/**
	 * Crops the {@code Croppable} to a {@code HyperCuboid}.
	 * 
	 * @param o  an origin vector
	 * @param s  a scale vector
	 * 
	 * 
	 * @see Vector
	 */
	public default void cropTo(Vector o, Vector s)
	{
		cropTo(HyperCuboid.create(o, s));
	}
	
	/**
	 * Crops the {@code Croppable} to a {@code HyperCuboid}.
	 * 
	 * @param o  an origin point
	 * @param s  a scale arrow
	 * 
	 * 
	 * @see Arrow
	 * @see Point
	 */
	public default void cropTo(Point o, Arrow s)
	{
		cropTo(HyperCuboid.create(o, s));
	}
}