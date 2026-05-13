package waffles.utils.dev.utilities.views;

import waffles.utils.geom.spaces.arboreal.NodalSpace;
import waffles.utils.geom.spaces.arboreal.nodal.SpatialNodal;

/**
 * A {@code ViewSpace} defines a {@code NodalSpace} with a {@code Viewport}.
 *
 * @author Waffles
 * @since Apr 20, 2026
 * @version 1.1
 *
 *
 * @param <N>  a node type
 * @see NodalSpace
 * @see Viewable
 */
public interface ViewSpace<N extends SpatialNodal> extends NodalSpace<N>, Viewable
{
	@Override
	public abstract N Root();
}