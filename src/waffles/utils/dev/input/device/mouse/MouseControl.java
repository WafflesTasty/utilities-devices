package waffles.utils.dev.input.device.mouse;

/**
 * A {@code MouseControl} defines controls on a {@code MouseDevice}.
 *
 * @author Waffles
 * @since Jul 18, 2026
 * @version 1.1
 */
public enum MouseControl
{
	/**
	 * Button 1 is usually LMB.
	 */
	BUTTON_1,
	/**
	 * Button 2 is usually RMB.
	 */
	BUTTON_2,
	/**
	 * Button 3 is the scroll button.
	 */
	BUTTON_3,
	/**
	 * Button 4 is an optional button.
	 */
	BUTTON_4,
	/**
	 * Button 5 is an optional button.
	 */
	BUTTON_5,
	
	/**
	 * The x-axis moves the mouse left and right.
	 */
	X_AXIS,
	/**
	 * The y-axis moves the mouse forward and backward.
	 */
	Y_AXIS,
	/**
	 * The z-axis scrolls the mouse wheel.
	 */
	Z_AXIS;
}