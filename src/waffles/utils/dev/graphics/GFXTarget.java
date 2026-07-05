package waffles.utils.dev.graphics;

import waffles.utils.geom.shapes.bounds.convex.cuboid.BNDCuboid;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spatial.bounds.owners.Bounded;
import waffles.utils.geom.spatial.maps.data.Axial;
import waffles.utils.geom.spatial.maps.data.unary.Scaled;

/**
 * A {@code GFXTarget} defines an n-dimensional render surface for the GPU.
 *
 * @author Waffles
 * @since Jun 16, 2026
 * @version 1.1
 *
 * 
 * @see Bounded
 * @see Scaled
 * @see Axial
 */
public interface GFXTarget extends Axial, Bounded, Scaled.Mutable
{
	/**
	 * Changes the size of the {@code GFXTarget}.
	 * 
	 * @param dims  asset dimensions
	 */
	public default void setScale(int... dims)
	{
		int ord = dims.length;
		float[] s = new float[ord];
		for(int k = 0; k < ord; k++)
		{
			s[k] = dims[k];
		}
		
		setScale(new Arrow(s));
	}
	
	
	@Override
	public default BNDCuboid Bounds()
	{
		return (BNDCuboid) () -> HyperCuboid.create(Origin(), Scale());
	}
	
	@Override
	public default Point Origin()
	{
		return Scale().over(2f);
	}
}