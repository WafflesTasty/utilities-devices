package waffles.utils.dev.buffers;

import waffles.utils.dacs.utilities.Volatile;
import waffles.utils.dev.buffers.hints.BufferHints;
import waffles.utils.dev.buffers.link.BufferLink;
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
 * @see GFXMemory
 * @see BufferLink
 * @see Volatile
 */
public interface GFXBuffer extends GFXMemory.Data, BufferLink, Volatile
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
	
	
	@Override
	public default void clear()
	{
		Delegate().clear();
	}
}