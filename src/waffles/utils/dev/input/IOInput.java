package waffles.utils.dev.input;

import java.util.EnumSet;

import waffles.utils.dev.input.InputDevice.Tool;
import waffles.utils.dev.utilities.events.DelayEvent;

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
	 * A {@code Settings} defines settings for an {@code IOInput}.
	 *
	 * @author Waffles
	 * @since 17 Jul 2020
	 * @version 1.0
	 */
	public static interface Settings
	{	
		/**
		 * Returns the {@code IOInput} rate.
		 * 
		 * @return  a frame rate
		 */
		public abstract long InputRate();
		
		/**
		 * Changes the {@code IOInput} rate.
		 * 
		 * @param r  a frame rate
		 */
		public abstract void setInputRate(long r);
		
		/**
		 * Returns {@code IOInput} tools.
		 * 
		 * @return  a tool set
		 * 
		 * 
		 * @see EnumSet
		 * @see Tool
		 */
		public default EnumSet<Tool> Tools()
		{
			return EnumSet.allOf(Tool.class);
		}
	}
	
	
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