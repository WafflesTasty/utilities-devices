package waffles.utils.dev.utilities.assets.config;

/**
 * A {@code Wrapping} defines edge wrapping for a {@code GFXAsset}.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.0
 */
public enum Wrapping
{
	/**
	 * Do not draw beyond the edge of the asset.
	 */
	NONE,
	/**
	 * Clamp coordinates to the edge of the asset.
	 */
	CLAMP_TO_EDGE,
	/**
	 * Mirror and repeat coordinates of the asset.
	 */
	MIRROR_REPEAT,
	/**
	 * Repeat coordinates of the asset.
	 */
	REPEAT,
}