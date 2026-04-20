package waffles.utils.dev.input.handler.keyboard;

import waffles.utils.dev.input.device.KeyDevice;
import waffles.utils.dev.input.device.keyboard.KeyCode;
import waffles.utils.dev.input.device.keyboard.KeyEvent;
import waffles.utils.dev.input.handler.InputHandler;

/**
 * A {@code KeyHandler} defines an {@code InputHandler} for a {@code KeyDevice}.
 *
 * @author Waffles
 * @since Apr 13, 2026
 * @version 1.1
 *
 *
 * @see InputHandler
 * @see KeyDevice
 * @see KeyEvent
 */
public interface KeyHandler extends InputHandler<KeyEvent>, KeyDevice<KeyEvent>
{
	/**
	 * Checks if a key is armed in the {@code KeyHandler}.
	 * 
	 * @param c  a key code
	 * @return  {@code true} if armed
	 * 
	 * 
	 * @see KeyCode
	 */
	public default boolean isArmed(KeyCode c)
	{
		return false;
	}
}
