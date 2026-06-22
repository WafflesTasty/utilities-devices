package waffles.utils.dev.graphics.assets;

import waffles.utils.dacs.files.assets.Image;
import waffles.utils.dev.graphics.GFXTarget;
import waffles.utils.dev.utilities.assets.AssetHints;
import waffles.utils.dev.utilities.assets.config.Magnifier;
import waffles.utils.dev.utilities.assets.config.Wrapping;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.sys.memory.GFXMemory;

/**
 * A {@code GFXAsset} defines a {@code GFXTarget} loaded with images.
 *
 * @author Waffles
 * @since Jun 17, 2026
 * @version 1.1
 *
 * 
 * @see GFXMemory
 * @see GFXTarget
 */
public interface GFXAsset extends GFXMemory.Data, GFXTarget
{	
	/**
	 * Loads an image into a level of the {@code GFXAsset}.
	 * 
	 * @param img  an image to load
	 * @param idx  an offset index
	 * 
	 * 
	 * @see Image
	 */
	public default void load(Image img, int... idx)
	{
		load(img, 0, idx);
	}
	
	/**
	 * Loads an image into a level of the {@code GFXAsset}.
	 * 
	 * @param img  an image to load
	 * @param lod  a level of detail
	 * @param idx  an offset index
	 * 
	 * 
	 * @see Image
	 */
	public abstract void load(Image img, int lod, int... idx);
	
	
	/**
	 * Changes the detail of the {@code GFXAsset}.
	 * 
	 * @param min  a minimum level
	 * @param max  a maximum level
	 */
	public abstract void setLOD(int min, int max);
	
	/**
	 * Changes the magnifier of the {@code GFXAsset}.
	 * 
	 * @param m  a magnifier set
	 * 
	 * 
	 * @see Magnifier
	 */
	public abstract void setMagnifier(Magnifier... m);
		
	/**
	 * Changes the wrapping of the {@code GFXAsset}.
	 * 
	 * @param w  a wrapping set
	 * 
	 * 
	 * @see Wrapping
	 */
	public abstract void setWrapping(Wrapping... w);
	
	/**
	 * Returns the hints of the {@code GFXAsset}.
	 * 
	 * @return  asset hints
	 * 
	 * 
	 * @see AssetHints
	 */
	public abstract AssetHints Hints();


	@Override
	public default Arrow Scale()
	{
		return Hints().Scale();
	}
}