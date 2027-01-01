package waffles.utils.dev.gfx.assets;

import waffles.utils.dacs.files.assets.Image;
import waffles.utils.dev.gfx.assets.GFXVoxel.Face;
import waffles.utils.dev.utilities.assets.sprite.SpriteHints;

/**
 * A {@code GFXVoxelMap} defines a {@code GFXAsset} as a voxel atlas.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.0
 * 
 * 
 * @see GFXAsset
 */
public interface GFXVoxelMap extends GFXAsset
{	
	/**
	 * Loads a sprite into a level of the {@code GFXSpriteMap}.
	 * 
	 * @param img  an image to load
	 * @param spr  a sprite index
	 * @param f    a voxel face
	 * 
	 * 
	 * @see Image
	 * @see Face
	 */
	public default void load(Image img, int spr, Face f)
	{
		load(img, 0, spr, f);
	}
	
	/**
	 * Loads a sprite into a level of the {@code GFXVoxelMap}.
	 * 
	 * @param img  an image to load
	 * @param lod  a level of detail
	 * @param spr  a sprite index
	 * @param f    a voxel face
	 * 
	 * 
	 * @see Image
	 * @see Face
	 */
	public default void load(Image img, int lod, int spr, Face f)
	{
		int ord = Dimension();
		int[] dim = new int[ord + 1];
		dim[Dimension()] = 6 * spr + f.ID();
		load(img, lod, dim);
	}
	
	/**
	 * Saves a sprite from a level of the {@code GFXVoxelMap}.
	 * 
	 * @param lod  a level of detail
	 * @param spr  a sprite index
	 * @param f    a voxel face
	 * @return  a texture image
	 * 
	 * 
	 * @see Image
	 * @see Face
	 */
	public default Image save(int lod, int spr, Face f)
	{
		int ord = Dimension();
		int[] dim = new int[ord + 1];
		dim[Dimension()] = 6 * spr + f.ID();
		return save(lod, dim);
	}
	
	/**
	 * Saves a sprite from a level of the {@code GFXSpriteMap}.
	 * 
	 * @param spr  a sprite index
	 * @param f    a voxel face
	 * @return  a texture image
	 * 
	 * 
	 * @see Image
	 * @see Face
	 */
	public default Image save(int spr, Face f)
	{
		return save(0, spr, f);
	}

	
	@Override
	public abstract SpriteHints Hints();
}