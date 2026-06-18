package waffles.utils.dev.gfx;

import waffles.utils.geom.shapes.bounds.convex.cuboid.BNDCuboid2D;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.spatial.bounds.Bounds2D;
import waffles.utils.geom.spatial.bounds.owners.Bounded2D;
import waffles.utils.geom.spatial.maps.data.Axial2D;

/**
 * A {@code GFXTarget} defines a bounded rendering surface for the GPU.
 *
 * @author Waffles
 * @since Jun 16, 2026
 * @version 1.1
 *
 * 
 * @see Bounded2D
 * @see Axial2D
 */
public interface GFXTarget extends Axial2D, Bounded2D
{
	@Override
	public default Bounds2D Bounds()
	{
		return (BNDCuboid2D) () -> HyperCuboid.create(Origin(), Scale());
	}
}