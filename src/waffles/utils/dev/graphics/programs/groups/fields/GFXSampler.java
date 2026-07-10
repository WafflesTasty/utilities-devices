package waffles.utils.dev.graphics.programs.groups.fields;

import waffles.utils.dev.graphics.assets.GFXAsset;

/**
 * A {@code GFXSampler} defines a {@code GFXField} for assets.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see GFXAsset
 * @see GFXField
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