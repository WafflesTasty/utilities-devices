package waffles.utils.dev.gfx.assets;

import waffles.utils.dacs.files.assets.Image;
import waffles.utils.dev.gfx.GFXAsset;
import waffles.utils.tools.patterns.properties.counters.Discernible;

/**
 * A {@code GFXCubeMap} defines a {@code GFXAsset} as a cube map.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.0
 * 
 * 
 * @see GFXAsset
 */
public interface GFXCubeMap extends GFXAsset
{	
	/**
	 * A {@code Face} defines a face of a {@code GFXCubeMap}.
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
	 * Loads an image into a face of the {@code GFXCubeMap}.
	 * 
	 * @param img  an image to load
	 * @param lod  a level of detail
	 * @param f    a cube map face
	 * 
	 * 
	 * @see Image
	 */
	public default void load(Image img, int lod, Face f)
	{
		load(img, lod, new int[]{0, 0, f.ID()});
	}
	
	/**
	 * Loads an image into a face of the {@code GFXCubeMap}.
	 * 
	 * @param img  an image to load
	 * @param f    a cube map face
	 * 
	 * 
	 * @see Image
	 */
	public default void load(Image img, Face f)
	{
		load(img, 0, f);
	}
}