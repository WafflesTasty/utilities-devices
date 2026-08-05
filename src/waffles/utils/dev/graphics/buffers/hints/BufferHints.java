package waffles.utils.dev.graphics.buffers.hints;

import waffles.utils.dev.graphics.buffers.link.BufferAccess.Operand;

/**
 * A {@code BufferHints} defines settings for a {@code GFXBuffer}.
 *
 * @author Waffles
 * @since 12 May 2020
 * @version 1.0
 */
@FunctionalInterface
public interface BufferHints
{	
	/**
	 * Returns a {@code GFXBuffer} byte size.
	 * 
	 * @return  a byte size
	 */
	public abstract int ByteSize();
	
	/**
	 * Returns a {@code GFXBuffer} access rate.
	 * 
	 * @return  a buffer rate
	 * 
	 * 
	 * @see BufferRate
	 */
	public default BufferRate Rate()
	{
		return BufferRate.DYNAMIC;
	}
	
	/**
	 * Returns a {@code GFXBuffer} operand.
	 * 
	 * @return  an access operand
	 * 
	 * 
	 * @see Operand
	 */
	public default Operand Operand()
	{
		return Operand.READ_WRITE;
	}
}