package waffles.utils.dev.utilities.views.frame;

import waffles.utils.alg.lin.measure.vector.Vector;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spatial.bounds.Bounds;
import waffles.utils.geom.spatial.bounds.owners.Bounded;

/**
 * A {@code Frameable} can be framed in a {@code HyperCuboid}.
 *
 * @author Waffles
 * @since Apr 15, 2026
 * @version 1.1
 *
 * 
 * @see Bounded
 */
public interface Frameable extends Bounded
{
	/**
	 * Returns the frame of the {@code Frameable}.
	 * 
	 * @return  a cuboid frame
	 * 
	 * 
	 * @see HyperCuboid
	 */
	public abstract HyperCuboid Frame();
	
	/**
	 * Frames the {@code Frameable} to a {@code HyperCuboid}.
	 * 
	 * @param c  cuboid bounds
	 * 
	 * 
	 * @see HyperCuboid
	 */
	public abstract void frameTo(HyperCuboid c);

	/**
	 * Frames the {@code Frameable} to a {@code HyperCuboid}.
	 * 
	 * @param o  an origin vector
	 * @param s  a scale vector
	 * 
	 * 
	 * @see Vector
	 */
	public default void frameTo(Vector o, Vector s)
	{
		frameTo(HyperCuboid.create(o, s));
	}
	
	/**
	 * Frames the {@code Frameable} to a {@code HyperCuboid}.
	 * 
	 * @param o  an origin point
	 * @param s  a scale arrow
	 * 
	 * 
	 * @see Arrow
	 * @see Point
	 */
	public default void frameTo(Point o, Arrow s)
	{
		frameTo(HyperCuboid.create(o, s));
	}
	
	/**
	 * Frames the {@code Frameable} to a {@code HyperCuboid}.
	 * 
	 * @param s  a scale arrow
	 * 
	 * 
	 * @see Arrow
	 */
	public default void frameTo(Arrow s)
	{
		frameTo(s.times(0.5f), s);
	}
	
	
	@Override
	public default Bounds Bounds()
	{
		return Frame().Bounds();
	}
}