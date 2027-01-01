package waffles.utils.dev.gfx.assets;

import waffles.utils.dacs.files.assets.Image;
import waffles.utils.dev.utilities.assets.sprite.SpriteHints;

/**
 * A {@code GFXSpriteMap} defines a {@code GFXAsset} as a sprite atlas.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.0
 * 
 * 
 * @see GFXAsset
 */
public interface GFXSpriteMap extends GFXAsset
{	
	/**
	 * Loads a sprite into a level of the {@code GFXSpriteMap}.
	 * 
	 * @param img  an image to load
	 * @param spr  a sprite index
	 * 
	 * 
	 * @see Image
	 */
	public default void load(Image img, int spr)
	{
		load(img, 0, spr);
	}
	
	/**
	 * Loads a sprite into a level of the {@code GFXSpriteMap}.
	 * 
	 * @param img  an image to load
	 * @param lod  a level of detail
	 * @param spr  a sprite index
	 * 
	 * 
	 * @see Image
	 */
	public default void load(Image img, int lod, int spr)
	{
		int ord = Dimension();
		int[] dim = new int[ord + 1];
		dim[Dimension()] = spr;
		load(img, lod, dim);
	}
	
	/**
	 * Saves a sprite from a level of the {@code GFXSpriteMap}.
	 * 
	 * @param lod  a level of detail
	 * @param spr  a sprite index
	 * @return  a texture image
	 * 
	 * 
	 * @see Image
	 */
	public default Image save(int lod, int spr)
	{
		int ord = Dimension() + 1;
		int[] dim = new int[ord];
		dim[Dimension()] = spr;
		return save(lod, dim);
	}
	
	/**
	 * Saves a sprite from a level of the {@code GFXSpriteMap}.
	 * 
	 * @param spr  a sprite index
	 * @return  a texture image
	 * 
	 * 
	 * @see Image
	 */
	public default Image save(int spr)
	{
		return save(0, spr);
	}

	
	@Override
	public abstract SpriteHints Hints();
}