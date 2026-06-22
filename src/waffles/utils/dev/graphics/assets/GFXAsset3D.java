package waffles.utils.dev.graphics.assets;

import waffles.utils.dev.graphics.GFXTarget3D;
import waffles.utils.geom.shapes.points.Arrow;

/**
 * A {@code GFXAsset2D} defines a three-dimensional {@code GFXAsset}.
 *
 * @author Waffles
 * @since Jun 18, 2026
 * @version 1.1
 * 
 * 
 * @see GFXTarget3D
 * @see GFXAsset
 */
public interface GFXAsset3D extends GFXAsset, GFXTarget3D
{
	@Override
	public default Arrow Scale()
	{
		return GFXAsset.super.Scale();
	}
}