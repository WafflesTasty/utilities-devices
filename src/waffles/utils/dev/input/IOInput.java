package waffles.utils.dev.input;

import waffles.utils.dev.input.InputDevice.Tool;
import waffles.utils.dev.utilities.DelayEvent;

/**
 * An {@code IOInput} encapsulates {@code InputDevice} behavior for an {@code IODevice}.
 *
 * @author Waffles
 * @since 24 Mar 2025
 * @version 1.1
 * 
 * 
 * @see DelayEvent
 */
public interface IOInput extends DelayEvent
{	
	/**
	 * Returns an active device in the {@code IOInput}.
	 * 
	 * @param tool  an input tool
	 * @return  an input device
	 * 
	 * 
	 * @see InputDevice
	 * @see Tool
	 */
	public abstract InputDevice<?> Device(Tool tool);
	
	
	@Override
	public default void onPulse(long beat)
	{
		for(Tool tool : Tool.values())
		{
			Device(tool).onUpdate(beat);
		}
	}
}