package waffles.utils.dev.input.device;

import waffles.utils.dev.input.InputDevice;
import waffles.utils.dev.input.device.keyboard.KeyEvent;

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
	 * @return  {@code true} if typed
	 */
	public default boolean onType(E evt)
	{
		return false;
	}
	
	
	@Override
	public default Tool Tool()
	{
		return Tool.KEYBOARD;
	}
}