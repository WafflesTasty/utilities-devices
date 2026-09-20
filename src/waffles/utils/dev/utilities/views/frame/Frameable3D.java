package waffles.utils.dev.utilities.views.frame;

import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid3D;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spatial.bounds.Bounds3D;
import waffles.utils.geom.spatial.bounds.owners.Bounded3D;

/**
 * A {@code Frameable3D} can be framed in a {@code Cuboid}.
 *
 * @author Waffles
 * @since Apr 15, 2026
 * @version 1.1
 *
 * 
 * @see Bounded3D
 * @see Frameable
 */
public interface Frameable3D extends Frameable, Bounded3D
{
	/**
	 * Frames the {@code Frameable3D} to a {@code Cuboid}.
	 * 
	 * @param x  an x-coordinate
	 * @param y  an y-coordinate
	 * @param z  an z-coordinate
	 * @param w  a frame width
	 * @param h  a frame height
	 * @param d  a frame depth
	 */
	public default void frameTo(float x, float y, float z, float w, float h, float d)
	{
		frameTo(new Point(x, y, z, 1f), new Arrow(w, h, d));
	}
	
	/**
	 * Frames the {@code Frameable3D} to a {@code Cuboid}.
	 * 
	 * @param w  a frame width
	 * @param h  a frame height
	 * @param d  a frame depth
	 */
	public default void frameTo(float w, float h, float d)
	{
		frameTo(0f, 0f, 0f, w, h, d);
	}
	
	
	@Override
	public abstract HyperCuboid3D Frame();
	
	@Override
	public default Bounds3D Bounds()
	{
		return Frame().Bounds();
	}
}