package waffles.utils.dev.graphics.frames.canvas;

import waffles.utils.dev.graphics.GFXTarget2D;
import waffles.utils.dev.graphics.frames.GFXFrame;
import waffles.utils.dev.utilities.assets.AssetData;
import waffles.utils.geom.spatial.maps.data.unary.Scaled2D;
import waffles.utils.sys.memory.GFXMemory;

/**
 * A {@code GFXCanvas} defines a {@code GFXTarget2D} as a draw surface.
 *
 * @author Waffles
 * @since 09 Feb 2023
 * @version 1.0
 * 
 * 
 * @see GFXTarget2D
 * @see GFXMemory
 * @see Scaled2D
 */
public interface GFXCanvas extends GFXMemory.Data, GFXTarget2D, Scaled2D.Mutable
{		
	/**
	 * Returns the asset type of the {@code GFXCanvas}.
	 * 
	 * @return  a data type
	 * 
	 * 
	 * @see AssetData
	 */
	public abstract AssetData Type();
	
	/**
	 * Returns the frame of the {@code GFXCanvas}.
	 * 
	 * @return  a parent frame
	 * 
	 * 
	 * @see GFXFrame
	 */
	public abstract GFXFrame Frame();
}