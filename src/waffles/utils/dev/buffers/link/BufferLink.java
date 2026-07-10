package waffles.utils.dev.buffers.link;

import waffles.utils.dacs.utilities.DataLink;
import waffles.utils.dev.buffers.link.BufferAccess.Operand;
import waffles.utils.tools.patterns.basic.Disposable;

/**
 * A {@code BufferLink} manages a {@code GFXBuffer} data link.
 *
 * @author Waffles
 * @since 29 Nov 2023
 * @version 1.1
 * 
 * 
 * @see BufferAccess
 * @see Disposable
 * @see DataLink
 */
public interface BufferLink extends Disposable, DataLink<BufferAccess, Boolean>
{
	/**
	 * Opens the full {@code BufferLink}.
	 * 
	 * @param ops  a buffer operand
	 * @return {@code true} if successful
	 * 
	 * 
	 * @see Operand
	 */
	public default Boolean connect(Operand ops)
	{
		return connect(new BufferAccess(ops));		
	}

	/**
	 * Opens the full {@code BufferLink}.
	 * 
	 * @return {@code true} if successful
	 */
	@Override
	public default Boolean connect()
	{
		return connect(Operand.READ_WRITE);
	}
}