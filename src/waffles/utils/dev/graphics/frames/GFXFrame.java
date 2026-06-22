package waffles.utils.dev.graphics.frames;

import waffles.utils.dev.graphics.GFXTarget2D;
import waffles.utils.dev.graphics.frames.GFXSurface.Attachment;
import waffles.utils.dev.graphics.frames.buffers.GFXColorBuffer;
import waffles.utils.dev.graphics.frames.buffers.GFXDepthBuffer;
import waffles.utils.dev.graphics.frames.buffers.GFXStencilBuffer;
import waffles.utils.geom.spatial.maps.data.unary.Scaled2D;
import waffles.utils.sys.memory.GFXMemory;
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
 * @see GFXTarget2D
 * @see GFXMemory
 * @see Activator
 * @see Scaled2D
 */
public interface GFXFrame extends GFXMemory.Data, GFXTarget2D, Activator, Scaled2D.Mutable
{	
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
	 * Changes the draw buffer of the {@code GFXFrame}.
	 * 
	 * @param a  an attachment
	 * 
	 * 
	 * @see Attachment
	 */
	public abstract void setDrawBuffer(Attachment a);
	
	/**
	 * Changes the read buffer of the {@code GFXFrame}.
	 * 
	 * @param a  an attachment
	 * 
	 * 
	 * @see Attachment
	 */
	public abstract void setReadBuffer(Attachment a);
	
	/**
	 * Changes the buffer of the {@code GFXFrame}.
	 * 
	 * @param a  an attachment
	 * 
	 * 
	 * @see Attachment
	 */
	public default void setBuffer(Attachment a)
	{
		setDrawBuffer(a);
		setReadBuffer(a);
	}
	
	/**
	 * Changes the buffer of the {@code GFXFrame}.
	 * 
	 * @param idx  a color index
	 */
	public default void setBuffer(int idx)
	{
		setBuffer(Attachment.valueOf("COLOR_" + idx));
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