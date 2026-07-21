package waffles.utils.dev.input.device.mouse;

import java.util.EnumSet;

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

	
	/**
	 * Derives a {@code MouseControl} from a {@code MouseButton}.
	 * 
	 * @param b  a mouse button
	 * @return   a mouse control
	 * 
	 * 
	 * @see MouseButton
	 */
	public static MouseControl from(MouseButton b)
	{
		switch(b)
		{
		case LEFT:
			return BUTTON_1;
		case RIGHT:
			return BUTTON_2;
		case MIDDLE:
			return BUTTON_3;
		case NONE:
		default:
			return null;
		}
	}

	/**
	 * Returns all {@code MouseControl} buttons.
	 * 
	 * @return  a button set
	 * 
	 * 
	 * @see EnumSet
	 */
	public static EnumSet<MouseControl> Buttons()
	{
		return EnumSet.of(BUTTON_1, BUTTON_2, BUTTON_3, BUTTON_4, BUTTON_5);
	}
	
	/**
	 * Returns all {@code MouseControl} axes.
	 * 
	 * @return  an axis set
	 * 
	 * 
	 * @see EnumSet
	 */
	public static EnumSet<MouseControl> Axes()
	{
		return EnumSet.of(X_AXIS, Y_AXIS, Z_AXIS);
	}
}