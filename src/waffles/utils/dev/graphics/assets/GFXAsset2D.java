package waffles.utils.dev.graphics.assets;

import waffles.utils.dev.graphics.GFXTarget2D;
import waffles.utils.geom.shapes.points.Arrow;

/**
 * A {@code GFXAsset2D} defines a two-dimensional {@code GFXAsset}.
 *
 * @author Waffles
 * @since Jun 18, 2026
 * @version 1.1
 * 
 * 
 * @see GFXTarget2D
 * @see GFXAsset
 */
public interface GFXAsset2D extends GFXAsset, GFXTarget2D
{
	@Override
	public default Arrow Scale()
	{
		return GFXAsset.super.Scale();
	}
}