package waffles.utils.dev.window.frames;

import waffles.utils.dev.gfx.GFXTarget2D;
import waffles.utils.dev.memory.GFXMemory;
import waffles.utils.dev.window.frames.GFXSurface.Attachment;
import waffles.utils.dev.window.frames.buffers.GFXColorBuffer;
import waffles.utils.dev.window.frames.buffers.GFXDepthBuffer;
import waffles.utils.dev.window.frames.buffers.GFXStencilBuffer;
import waffles.utils.tools.patterns.basic.Activator;

/**
 * A {@code GFXFrame} defines a {@code GFXTarget} as an intermediate frame.
 * Each frame defines a depth & stencil buffer, and a set of color buffers.
 * 
 * @author Waffles
 * @since 20 Jan 2021
 * @version 1.0
 * 
 * 
 * @see GFXMemory
 * @see GFXTarget2D
 * @see Activator
 */
public interface GFXFrame extends GFXMemory.Data, GFXTarget2D, Activator
{	
	/**
	 * Counts surfaces in the {@code GFXFrame}.
	 * 
	 * @return  a surface count
	 */
	public abstract int MaxSurfaces();
	
	/**
	 * Returns a surface of the {@code GFXFrame}.
	 * 
	 * @param a  an attachment
	 * @return  a graphics surface
	 * 
	 * 
	 * @see Attachment
	 * @see GFXSurface
	 */
	public abstract GFXSurface Surface(Attachment a);
	
	/**
	 * Changes the draw buffers of the {@code GFXFrame}.
	 * 
	 * @param a  an attachment set
	 * 
	 * 
	 * @see Attachment
	 */
	public abstract void setDrawBuffer(Attachment... a);
	
	/**
	 * Changes the read buffers of the {@code GFXFrame}.
	 * 
	 * @param a  an attachment set
	 * 
	 * 
	 * @see Attachment
	 */
	public abstract void setReadBuffer(Attachment a);
		
	/**
	 * Changes the buffer of the {@code GFXFrame}.
	 * 
	 * @param idx  an attachment index
	 */
	public default void setDrawBuffer(int... idx)
	{
		Attachment[] set = new Attachment[idx.length];
		for(int k = 0; k < idx.length; k++)
		{
			set[k] = Attachment.valueOf("COLOR_" + idx[k]);
		}
		
		setDrawBuffer(set);
	}
	

	/**
	 * Returns a color buffer of the {@code GFXFrame}.
	 * 
	 * @param idx  a buffer index
	 * @return  a color buffer
	 * 
	 * 
	 * @see GFXColorBuffer
	 */
	public default GFXColorBuffer ColorBuffer(int idx)
	{
		return (GFXColorBuffer) Surface(Attachment.valueOf("COLOR_" + idx));
	}
	
	/**
	 * Returns the stencil buffer of the {@code GFXFrame}.
	 * 
	 * @return  a stencil buffer
	 * 
	 * 
	 * @see GFXStencilBuffer
	 */
	public default GFXStencilBuffer StencilBuffer()
	{
		return (GFXStencilBuffer) Surface(Attachment.STENCIL);
	}
	
	/**
	 * Returns the depth buffer of the {@code GFXFrame}.
	 * 
	 * @return  a depth buffer
	 * 
	 * 
	 * @see GFXDepthBuffer
	 */
	public default GFXDepthBuffer DepthBuffer()
	{
		return (GFXDepthBuffer) Surface(Attachment.DEPTH);
	}
}