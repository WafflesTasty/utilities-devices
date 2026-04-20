package waffles.utils.dev.utilities.views.crop;

import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid2D;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;

/**
 * A {@code Croppable2D} can be cropped in a {@code Rectangle}.
 *
 * @author Waffles
 * @since Apr 15, 2026
 * @version 1.1
 *
 * 
 * @see Croppable
 */
public interface Croppable2D extends Croppable
{
	@Override
	public abstract HyperCuboid2D Region();
	
	/**
	 * Crops the {@code Croppable2D} to a {@code Rectangle}.
	 * 
	 * @param x  an x-coordinate
	 * @param y  an y-coordinate
	 * @param w  a region width
	 * @param h  a region height
	 */
	public default void cropTo(float x, float y, float w, float h)
	{
		cropTo(new Point(x, y, 1f), new Arrow(w, h));
	}
}