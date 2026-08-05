package waffles.utils.dev.graphics.buffers;

import waffles.utils.dacs.utilities.Volatile;
import waffles.utils.dev.graphics.buffers.hints.BufferHints;
import waffles.utils.dev.graphics.buffers.link.BufferAccess;
import waffles.utils.dev.graphics.buffers.link.BufferLink;
import waffles.utils.dev.graphics.buffers.link.BufferAccess.Operand;
import waffles.utils.dev.input.InputDevice.Poll;
import waffles.utils.sys.GFXMemory;

/**
 * A {@code GFXBuffer} handles raw byte data in a buffer for the GPU.
 * A connection is established through a {@code BufferLink}.
 * 
 * @author Waffles
 * @since Sep 15, 2016
 * @version 1.0
 * 
 * 
 * @see BufferAccess
 * @see BufferLink
 * @see GFXMemory
 * @see Volatile
 */
public interface GFXBuffer extends GFXMemory.Data, BufferLink<BufferAccess>, Volatile
{		
	/**
	 * Returns {@code GFXBuffer} hints.
	 * 
	 * @return  buffer hints
	 * 
	 * 
	 * @see BufferHints
	 */
	public abstract BufferHints Hints();
	
	/**
	 * Opens a {@code GFXBuffer} connection.
	 * 
	 * @param ops  a buffer operand
	 * @return {@code true} if successful
	 * 
	 * 
	 * @see Operand
	 * @see Poll
	 */
	public default Poll connect(Operand ops)
	{
		return connect(new BufferAccess(ops));		
	}

	/**
	 * Opens the full {@code BufferLink}.
	 * 
	 * @return {@code true} if successful
	 * 
	 * 
	 * @see Poll
	 */
	@Override
	public default Poll connect()
	{
		return connect(Operand.READ_WRITE);
	}
}