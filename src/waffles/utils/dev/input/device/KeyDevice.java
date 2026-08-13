package waffles.utils.dev.input.device;

import waffles.utils.dev.input.InputDevice;
import waffles.utils.dev.input.device.keyboard.KeyEvent;
import waffles.utils.lang.utilities.enums.Request;

/**
 * A {@code KeyDevice} defines an {@code InputDevice} that emulates a keyboard.
 *
 * @author Waffles
 * @since Apr 13, 2026
 * @version 1.1
 *
 *
 * @param <E>  an event type
 * @see InputDevice
 * @see KeyEvent
 */
public interface KeyDevice<E extends KeyEvent> extends InputDevice<E>
{
	/**
	 * An event raised when a {@code KeyDevice} is typed.
	 * 
	 * @param evt  an input event
	 * @return     an input poll
	 */
	public default Request onType(E evt)
	{
		return Request.PENDING;
	}
	
	
	@Override
	public default Tool Tool()
	{
		return Tool.KEYBOARD;
	}
}