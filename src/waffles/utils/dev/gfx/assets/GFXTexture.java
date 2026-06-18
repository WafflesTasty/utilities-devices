package waffles.utils.dev.gfx.assets;

import waffles.utils.dacs.files.assets.Image;
import waffles.utils.dev.gfx.GFXAsset;

/**
 * A {@code GFXTexture} defines a {@code GFXAsset} as a flat texture.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.0
 * 
 * 
 * @see GFXAsset
 */
public interface GFXTexture extends GFXAsset
{		
	/**
	 * Loads an image into the {@code GFXTexture}.
	 * 
	 * @param img  an image to load
	 * @param lod  a level of detail
	 * 
	 * 
	 * @see Image
	 */
	public default void load(Image img, int lod)
	{
		load(img, lod, new int[Hints().Order()]);
	}

	/**
	 * Loads an image into the {@code GFXTexture}.
	 * 
	 * @param img  an image to load
	 * 
	 * 
	 * @see Image
	 */
	public default void load(Image img)
	{
		load(img, 0);
	}
}