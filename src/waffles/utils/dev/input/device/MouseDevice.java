package waffles.utils.dev.input.device;

import waffles.utils.dev.input.InputDevice;
import waffles.utils.dev.input.device.mouse.MouseEvent;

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
	 * An event raised when a {@code MouseDevice} is scrolled.
	 * 
	 * @param evt  an input event
	 * @return 	   an input poll
	 */
	public default Poll onScroll(E evt)
	{
		return Poll.PENDING;
	}
	
	/**
	 * An event raised when a {@code MouseDevice} is moved.
	 * 
	 * @param evt  an input event
	 * @return     an input poll
	 */
	public default Poll onMove(E evt)
	{
		return Poll.PENDING;
	}
	
	
	@Override
	public default Tool Tool()
	{
		return Tool.MOUSE;
	}
}