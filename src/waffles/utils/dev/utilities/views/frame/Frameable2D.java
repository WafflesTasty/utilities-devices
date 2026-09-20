package waffles.utils.dev.utilities.views.frame;

import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid2D;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spatial.bounds.Bounds2D;
import waffles.utils.geom.spatial.bounds.owners.Bounded2D;

/**
 * A {@code Frameable2D} can be framed in a {@code Rectangle}.
 *
 * @author Waffles
 * @since Apr 15, 2026
 * @version 1.1
 *
 * 
 * @see Bounded2D
 * @see Frameable
 */
public interface Frameable2D extends Frameable, Bounded2D
{	
	/**
	 * Frames the {@code Frameable2D} to a {@code Rectangle}.
	 * 
	 * @param x  an x-coordinate
	 * @param y  an y-coordinate
	 * @param w  a frame width
	 * @param h  a frame height
	 */
	public default void frameTo(float x, float y, float w, float h)
	{
		frameTo(new Point(x, y, 1f), new Arrow(w, h));
	}
	
	/**
	 * Frames the {@code Frameable2D} to a {@code Rectangle}.
	 * 
	 * @param w  a frame width
	 * @param h  a frame height
	 */
	public default void frameTo(float w, float h)
	{
		frameTo(w / 2, h / 2, w, h);
	}
	
	
	@Override
	public abstract HyperCuboid2D Frame();
	
	@Override
	public default Bounds2D Bounds()
	{
		return Frame().Bounds();
	}
}