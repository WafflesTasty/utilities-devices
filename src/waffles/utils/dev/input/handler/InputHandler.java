package waffles.utils.dev.input.handler;

import waffles.utils.dev.input.InputDevice;
import waffles.utils.dev.input.InputEvent;
import waffles.utils.lang.utilities.enums.Request;

/**
 * An {@code InputHandler} defines generic methods to handle user input.
 *
 * @author Waffles
 * @since Apr 12, 2026
 * @version 1.1
 *
 *
 * @param <E>  an event type
 * @see InputDevice
 * @see InputEvent
 */
public interface InputHandler<E extends InputEvent> extends InputDevice<E>
{	
	/**
	 * An event raised when an {@code InputHandler} is held.
	 * 
	 * @param evt  an input event
	 * @return     an input poll
	 */
	public default Request onHold(E evt)
	{
		return Request.PENDING;
	}
}