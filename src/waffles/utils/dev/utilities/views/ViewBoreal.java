package waffles.utils.dev.utilities.views;

import waffles.utils.geom.spaces.trees.SpatialBoreal;
import waffles.utils.geom.spaces.trees.SpatialNodal;

public interface ViewBoreal<N extends SpatialNodal> extends SpatialBoreal<N>
{
	public abstract ViewArea Viewport();
}