package waffles.utils.dev.input.device.mouse;

/**
 * A {@code MouseState} is a unique state of mouse focus,
 * which depends on whether a button has been clicked
 * or the mouse is hovering over an item.
 * 
 * @author Waffles
 * @since Feb 24, 2018
 * @version 1.0
 */
public enum MouseState
{
	/**
	 * The {@code Mouse} is inactive.
	 */
	IDLE,
	/**
	 * The {@code Mouse} has focus on an item.
	 */
	ARMABLE,
	/**
	 * The {@code Mouse} has focus and clicked an item.
	 */
	ACTIVATABLE,
	/**
	 * The {@code Mouse} has no focus but clicked an item.
	 */
	DISARMABLE;
}