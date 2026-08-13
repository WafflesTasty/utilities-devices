package waffles.utils.dev.input;

import waffles.utils.lang.utilities.enums.Request;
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
	 * @return     an input poll
	 */
	public default Request onArm(E evt)
	{
		return Request.PENDING;
	}

	/**
	 * An event raised when an {@code InputDevice} is disarmed.
	 * 
	 * @param evt  an input event
	 * @return     an input poll
	 */
	public default Request onDisarm(E evt)
	{
		return Request.PENDING;
	}

	
	@Override
	public default void onUpdate(long time)
	{
		// NOT APPLICABLE
	}
}