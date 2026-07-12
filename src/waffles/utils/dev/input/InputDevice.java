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
	 * A {@code Poll} defines an {@code InputDevice} poll state.
	 *
	 * @author Waffles
	 * @since Jul 11, 2026
	 * @version 1.1
	 */
	public enum Poll
	{
		/**
		 * An accepted {@code Poll}.
		 */
		ACCEPTED,
		/**
		 * A rejected {@code Poll}.
		 */
		REJECTED,
		/**
		 * A pending {@code Poll}.
		 */
		PENDING;
	}
	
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
	 * @return     an input poll
	 */
	public default Poll onArm(E evt)
	{
		return Poll.PENDING;
	}

	/**
	 * An event raised when an {@code InputDevice} is disarmed.
	 * 
	 * @param evt  an input event
	 * @return     an input poll
	 */
	public default Poll onDisarm(E evt)
	{
		return Poll.PENDING;
	}

	
	@Override
	public default void onUpdate(long time)
	{
		// NOT APPLICABLE
	}
}