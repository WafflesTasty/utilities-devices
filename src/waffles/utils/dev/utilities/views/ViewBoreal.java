package waffles.utils.dev.utilities.views;

import waffles.utils.geom.spaces.trees.SpatialBoreal;
import waffles.utils.geom.spaces.trees.SpatialNodal;

/**
 * A {@code ViewBoreal} defines a {@code SpatialBoreal} space with a {@code Viewable}.
 *
 * @author Waffles
 * @since Apr 20, 2026
 * @version 1.1
 *
 *
 * @param <N>  a node type
 * @see SpatialBoreal
 * @see SpatialNodal
 * @see Viewable
 */
public interface ViewBoreal<N extends SpatialNodal> extends SpatialBoreal<N>, Viewable
{
	// NOT APPLICABLE
}