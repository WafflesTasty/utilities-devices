package waffles.utils.dev.utilities.assets.config;

/**
 * A {@code Magnifier} defines magnification for a {@code GFXAsset}.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.0
 */
public enum Magnifier
{
	/**
	 * Find the nearest pixel of the average between mipmaps.
	 */
	AVG_MIPMAP_NEAREST,
	/**
	 * Interpolate pixels of the average between mipmaps.
	 */
	AVG_MIPMAP_LINEAR,
	/**
	 * Find the nearest pixel of the nearest mipmap.
	 */
	MIPMAP_NEAREST,
	/**
	 * Interpolate pixels of the nearest mipmap.
	 */
	MIPMAP_LINEAR,
	/**
	 * Find the nearest pixel on the asset.
	 */
	NEAREST,
	/**
	 * Interpolate pixels on the asset.
	 */
	LINEAR;
}