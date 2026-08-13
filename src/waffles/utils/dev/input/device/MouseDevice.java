package waffles.utils.dev.input.device;

import waffles.utils.dev.gfx.buffers.GFXCursor;
import waffles.utils.dev.input.InputDevice;
import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.lang.utilities.enums.Request;

/**
 * A {@code MouseDevice} defines an {@code InputDevice} that emulates a mouse.
 *
 * @author Waffles
 * @since Apr 13, 2026
 * @version 1.1
 *
 *
 * @param <E>  an event type
 * @see InputDevice
 * @see MouseEvent
 */
public interface MouseDevice<E extends MouseEvent> extends InputDevice<E>
{
	/**
	 * Changes the {@code Mouse} cursor.
	 * 
	 * @param c  a mouse cursor
	 * 
	 * 
	 * @see GFXCursor
	 */
	public default void set(GFXCursor c)
	{
		// NOT APPLICABLE
	}
	
	/**
	 * An event raised when a {@code MouseDevice} is scrolled.
	 * 
	 * @param evt  an input event
	 * @return 	   an input poll
	 */
	public default Request onScroll(E evt)
	{
		return Request.PENDING;
	}
	
	/**
	 * An event raised when a {@code MouseDevice} is moved.
	 * 
	 * @param evt  an input event
	 * @return     an input poll
	 */
	public default Request onMove(E evt)
	{
		return Request.PENDING;
	}
	
	
	@Override
	public default Tool Tool()
	{
		return Tool.MOUSE;
	}
}