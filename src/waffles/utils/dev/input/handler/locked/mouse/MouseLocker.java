package waffles.utils.dev.input.handler.locked.mouse;

import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.dev.input.handler.locked.InputLocker;
import waffles.utils.dev.input.handler.tools.MouseHandler;
import waffles.utils.dev.utilities.Lockable;
import waffles.utils.lang.utilities.enums.Request;

/**
 * A {@code MouseLocker} is an {@code InputLocker} for a {@code Mouse}.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 * 
 * @see InputLocker
 * @see MouseHandler
 * @see MouseEvent
 */
public interface MouseLocker extends InputLocker<MouseEvent>, MouseHandler
{
	/**
	 * A {@code MouseLocker.Base} implements a basic {@code MouseLocker}.
	 *
	 * @author Waffles
	 * @since Jul 11, 2026
	 * @version 1.1
	 *
	 *
	 * @see MouseLocker
	 * @see Lockable
	 */
	public static class Base extends Lockable.Base implements MouseLocker
	{
		// NOT APPLICABLE
	}
	
	
	@Override
	public default Request onScroll(MouseEvent evt)
	{
		if(isLocked())
		{
			return Request.REJECTED;
		}
		
		return Request.PENDING;
	}
	
	@Override
	public default Request onMove(MouseEvent evt)
	{
		if(isLocked())
		{
			return Request.REJECTED;
		}
		
		return Request.PENDING;
	}
	
	@Override
	public default Tool Tool()
	{
		return Tool.MOUSE;
	}
}