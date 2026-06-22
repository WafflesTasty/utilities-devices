package waffles.utils.dev.graphics;

import waffles.utils.geom.shapes.bounds.convex.cuboid.BNDCuboid3D;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spatial.bounds.owners.Bounded2D;
import waffles.utils.geom.spatial.bounds.owners.Bounded3D;
import waffles.utils.geom.spatial.maps.data.Axial2D;
import waffles.utils.geom.spatial.maps.data.Axial3D;

/**
 * A {@code GFXTarget} defines a bounded rendering surface for the GPU.
 *
 * @author Waffles
 * @since Jun 16, 2026
 * @version 1.1
 *
 * 
 * @see GFXTarget
 * @see Bounded2D
 * @see Axial2D
 */
public interface GFXTarget3D extends GFXTarget, Axial3D, Bounded3D
{
	@Override
	public default BNDCuboid3D Bounds()
	{
		return (BNDCuboid3D) () -> HyperCuboid.create(Origin(), Scale());
	}
	
	@Override
	public default Point Origin()
	{
		return GFXTarget.super.Origin();
	}
}