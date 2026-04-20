package waffles.utils.dev.input;

import waffles.utils.phys.utilities.events.SynchroEvent;

/**
 * An {@code InputDevice} defines a basic device for user input.
 *
 * @author Waffles
 * @since Apr 12, 2026
 * @version 1.1
 *
 *
 * @param <E>  an event type
 * @see SynchroEvent
 * @see InputEvent
 */
public interface InputDevice<E extends InputEvent> extends InputEvent, SynchroEvent
{
	/**
	 * A {@code Tool} defines an {@code InputDevice} type.
	 *
	 * @author Waffles
	 * @since Apr 12, 2026
	 * @version 1.1
	 */
	public static enum Tool
	{
		/**
		 * A keyboard device.
		 */
		KEYBOARD,
		/**
		 * A mouse device.
		 */
		MOUSE;
	}
	
	
	/**
	 * An event raised when an {@code InputDevice} is armed.
	 * 
	 * @param evt  an input event
	 * @return  {@code true} if armed
	 */
	public default boolean onArm(E evt)
	{
		return false;
	}

	/**
	 * An event raised when an {@code InputDevice} is disarmed.
	 * 
	 * @param evt  an input event
	 * @return  {@code true} if disarmed
	 */
	public default boolean onDisarm(E evt)
	{
		return false;
	}

	
	@Override
	public default void onUpdate(long time)
	{
		// NOT APPLICABLE
	}
}