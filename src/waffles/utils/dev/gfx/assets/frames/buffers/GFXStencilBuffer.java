package waffles.utils.dev.gfx.assets.frames.buffers;

import waffles.utils.dev.gfx.assets.frames.GFXSurface;

/**
 * A {@code GFXStencilBuffer} defines a stencil surface for a {@code GFXFrame}.
 *
 * @author Waffles
 * @since Jun 19, 2026
 * @version 1.1
 *
 * 
 * @see GFXSurface
 */
public interface GFXStencilBuffer extends GFXSurface
{	
	/**
	 * Clears the {@code GFXStencilBuffer}.
	 */
	public default void clear()
	{
		clear(0);
	}

	/**
	 * Clears the {@code GFXStencilBuffer}.
	 * 
	 * @param s  a stencil value
	 */
	public abstract void clear(int s);
	
	
	@Override
	public default Attachment Attachment()
	{
		return Attachment.STENCIL;
	}
}