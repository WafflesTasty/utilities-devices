package waffles.utils.dev.graphics.assets.frames.buffers;

import waffles.utils.dev.graphics.assets.frames.GFXSurface;

/**
 * A {@code GFXDepthBuffer} defines a depth surface for a {@code GFXFrame}.
 *
 * @author Waffles
 * @since Jun 19, 2026
 * @version 1.1
 *
 * 
 * @see GFXSurface
 */
public interface GFXDepthBuffer extends GFXSurface
{	
	/**
	 * Clears the {@code GFXDepthBuffer}.
	 */
	public default void clear()
	{
		clear(0f);
	}

	/**
	 * Clears the {@code GFXDepthBuffer}.
	 * 
	 * @param d  a depth value
	 */
	public abstract void clear(float d);
	
	
	@Override
	public default Attachment Attachment()
	{
		return Attachment.DEPTH;
	}
}