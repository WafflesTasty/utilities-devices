package waffles.utils.dev.utilities.views.crop;

import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid3D;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;

/**
 * A {@code Croppable3D} can be cropped in a {@code Cuboid}.
 *
 * @author Waffles
 * @since Apr 15, 2026
 * @version 1.1
 *
 * 
 * @see Croppable
 */
public interface Croppable3D extends Croppable
{
	@Override
	public abstract HyperCuboid3D Region();
	
	/**
	 * Crops the {@code Croppable3D} to a {@code Cuboid}.
	 * 
	 * @param x  an x-coordinate
	 * @param y  an y-coordinate
	 * @param z  an z-coordinate
	 * @param w  a region width
	 * @param h  a region height
	 * @param d  a region depth
	 */
	public default void cropTo(float x, float y, float z, float w, float h, float d)
	{
		cropTo(new Point(x, y, z, 1f), new Arrow(w, h, d));
	}
}