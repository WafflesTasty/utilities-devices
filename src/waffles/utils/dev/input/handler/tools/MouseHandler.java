package waffles.utils.dev.input.handler.tools;

import waffles.utils.dev.input.device.MouseDevice;
import waffles.utils.dev.input.device.mouse.MouseButton;
import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.dev.input.handler.InputHandler;

/**
 * A {@code KeyHandler} defines an {@code InputHandler} for a {@code MouseDevice}.
 *
 * @author Waffles
 * @since Feb 4, 2018
 * @version 1.0
 * 
 * 
 * @see InputHandler
 * @see MouseDevice
 * @see MouseEvent
 */
public interface MouseHandler extends InputHandler<MouseEvent>, MouseDevice<MouseEvent>
{
	/**
	 * Checks if a button is armed in the {@code MouseHandler}.
	 * 
	 * @param b  a mouse button
	 * @return  {@code true} if armed
	 * 
	 * 
	 * @see MouseButton
	 */
	public default boolean isArmed(MouseButton b)
	{
		return false;
	}
}