package waffles.utils.dev.utilities.assets.sprite;

import waffles.utils.dev.utilities.assets.AssetHints;

/**
 * An {@code SpriteHints} defines settings for a {@code GFXSpriteMap}.
 *
 * @author Waffles
 * @since Jun 18, 2026
 * @version 1.1
 *
 * 
 * @see AssetHints
 */
public interface SpriteHints extends AssetHints
{
	/**
	 * Returns a total sprite count.
	 * 
	 * @return  a sprite count
	 */
	public default int SpriteCount()
	{
		return Dimensions()[Order() - 1];
	}
}