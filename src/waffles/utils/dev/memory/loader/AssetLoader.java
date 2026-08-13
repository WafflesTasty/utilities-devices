package waffles.utils.dev.memory.loader;

import waffles.utils.dacs.files.assets.Image;
import waffles.utils.dev.gfx.assets.GFXAsset;
import waffles.utils.dev.gfx.assets.frames.GFXFrame;
import waffles.utils.dev.gfx.assets.frames.canvas.GFXCanvas;
import waffles.utils.dev.gfx.buffers.GFXBuffer;
import waffles.utils.dev.gfx.buffers.GFXCursor;
import waffles.utils.dev.gfx.buffers.hints.BufferHints;
import waffles.utils.dev.utilities.assets.AssetData;
import waffles.utils.dev.utilities.assets.AssetHints;

/**
 * An {@code AssetLoader} loads assets for a {@code GFXMemory}.
 *
 * @author Waffles
 * @since 14 Mar 2025
 * @version 1.1
 */
public interface AssetLoader
{		
	/**
	 * Creates a new {@code GFXAsset}.
	 * 
	 * @param h  asset hints
	 * @return   an asset
	 * 
	 * 
	 * @see AssetHints
	 */
	public abstract GFXAsset createAsset(AssetHints h);

	/**
	 * Creates a new {@code GFXCursor}.
	 * 
	 * @param icon  a cursor icon
	 * @param x  a hotspot x
	 * @param y  a hotspot y
	 * @return   a cursor
	 * 
	 * 
	 * @see GFXCursor
	 * @see Image
	 */
	public abstract GFXCursor createCursor(Image icon, int x, int y);
	
	/**
	 * Creates a new {@code GFXCanvas}.
	 * 
	 * @param f  a parent frame
	 * @param d  a data type
	 * @return   a canvas
	 * 
	 * 
	 * @see AssetData
	 * @see GFXCanvas
	 * @see GFXFrame
	 */
	public abstract GFXCanvas createCanvas(GFXFrame f, AssetData d);
	
	/**
	 * Creates a new {@code GFXBuffer}.
	 * 
	 * @param h  buffer hints
	 * @return   a buffer
	 * 
	 * 
	 * @see BufferHints
	 * @see GFXBuffer
	 */
	public abstract GFXBuffer createBuffer(BufferHints h);
}