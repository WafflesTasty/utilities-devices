package waffles.utils.dev.gfx.assets;

import waffles.utils.dacs.files.assets.Image;
import waffles.utils.tools.patterns.properties.Discernible;

/**
 * A {@code GFXVoxel} defines a {@code GFXAsset} as a cube map.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.1
 * 
 * 
 * @see GFXAsset
 */
public interface GFXVoxel extends GFXAsset
{	
	/**
	 * A {@code Face} defines a face of a {@code GFXVoxel}.
	 *
	 * @author Waffles
	 * @since 25 Jan 2023
	 * @version 1.0
	 * 
	 * 
	 * @see Discernible
	 */
	public static enum Face implements Discernible
	{
		/**
		 * Positive x-aligned face.
		 */
		X_POS(0),
		/**
		 * Negative x-aligned face.
		 */
		X_NEG(1),
		/**
		 * Positive y-aligned face.
		 */
		Y_POS(2),
		/**
		 * Negative y-aligned face.
		 */
		Y_NEG(3),
		/**
		 * Positive z-aligned face.
		 */
		Z_POS(4),
		/**
		 * Negative z-aligned face.
		 */
		Z_NEG(5);
		
		
		private int id;
		
		private Face(int id)
		{
			this.id = id;
		}
		
		@Override
		public int ID()
		{
			return id;
		}
	}


	/**
	 * Loads an image into a face of the {@code GFXVoxel}.
	 * 
	 * @param img  an image to load
	 * @param f    a voxel face
	 * 
	 * 
	 * @see Image
	 * @see Face
	 */
	public default void load(Image img, Face f)
	{
		load(img, 0, f);
	}
	
	/**
	 * Loads an image into a face of the {@code GFXVoxel}.
	 * 
	 * @param img  an image to load
	 * @param lod  a level of detail
	 * @param f    a voxel face
	 * 
	 * 
	 * @see Image
	 * @see Face
	 */
	public default void load(Image img, int lod, Face f)
	{
		load(img, lod, new int[]{0, 0, f.ID()});
	}
	
	/**
	 * Saves an image from a face of the {@code GFXVoxel}.
	 * 
	 * @param lod  a level of detail
	 * @param f    a voxel face
	 * @return  a texture image
	 * 
	 * 
	 * @see Image
	 * @see Face
	 */
	public default Image save(int lod, Face f)
	{
		return save(lod, new int[]{0, 0, f.ID()});
	}
	
	/**
	 * Saves an image from a face of the {@code GFXVoxel}.
	 * 
	 * @param f    a voxel face
	 * @return  a texture image
	 * 
	 * 
	 * @see Image
	 * @see Face
	 */
	public default Image save(Face f)
	{
		return save(0, f);
	}
}