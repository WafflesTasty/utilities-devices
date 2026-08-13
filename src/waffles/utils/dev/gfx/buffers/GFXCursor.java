package waffles.utils.dev.gfx.buffers;

import waffles.utils.dev.memory.GFXMemory;
import waffles.utils.tools.patterns.properties.counters.Handler;

/**
 * A {@code GFXCursor} is a hardware-accelerated mouse cursor.
 *
 * @author Waffles
 * @since 17 Jul 2020
 * @version 1.1
 * 
 * 
 * @see GFXMemory
 * @see Handler
 */
public interface GFXCursor extends GFXMemory.Data, Handler
{
	@Override
	public default int ID()
	{
		return (int) Handle();
	}
}