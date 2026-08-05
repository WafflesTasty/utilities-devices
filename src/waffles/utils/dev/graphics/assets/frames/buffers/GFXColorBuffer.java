package waffles.utils.dev.graphics.assets.frames.buffers;

import waffles.utils.dacs.utilities.color.Color;
import waffles.utils.dacs.utilities.color.Colors;
import waffles.utils.dev.graphics.assets.frames.GFXSurface;
import waffles.utils.tools.patterns.properties.Discernible;

/**
 * A {@code GFXColorBuffer} defines a color surface for a {@code GFXFrame}.
 *
 * @author Waffles
 * @since Jun 19, 2026
 * @version 1.1
 *
 * 
 * @see Discernible
 * @see GFXSurface
 */
public interface GFXColorBuffer extends GFXSurface, Discernible
{	
	/**
	 * Clears the {@code GFXColorBuffer}.
	 */
	public default void clear()
	{
		clear(Colors.BLANK);
	}
	
	/**
	 * Clears the {@code GFXColorBuffer}.
	 * 
	 * @param c  a color value
	 * 
	 * 
	 * @see Color
	 */
	public default void clear(Color c)
	{
		clear(c.RGBA());
	}

	/**
	 * Clears the {@code GFXColorBuffer}.
	 * 
	 * @param c  a color array
	 */
	public abstract void clear(float... c);
	
	
	@Override
	public default Attachment Attachment()
	{
		return Attachment.valueOf("COLOR_" + ID());
	}
	
	@Override
	public default int ID()
	{
		return Attachment().ID();
	}
}