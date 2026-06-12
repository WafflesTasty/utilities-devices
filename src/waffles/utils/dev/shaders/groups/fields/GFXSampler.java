package waffles.utils.dev.shaders.groups.fields;

import waffles.utils.sys.video.assets.GFXAsset;

/**
 * A {@code GFXSampler} defines a {@code GFXField} for assets.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see GFXField
 * @see GFXAsset
 */
public interface GFXSampler extends GFXField<GFXAsset>
{
	/**
	 * Checks if the {@code GFXSampler} is an atlas.
	 * 
	 * @return  {@code true} if an atlas
	 */
	public abstract boolean isAtlas();
}