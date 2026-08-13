package waffles.utils.dev.input.handler.locked.mouse;

import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.dev.input.handler.InputOwner;
import waffles.utils.dev.input.handler.locked.InputFocuser;
import waffles.utils.dev.input.handler.tools.MouseHandler;
import waffles.utils.lang.utilities.enums.Request;

/**
 * A {@code MouseFocuser} is an {@code InputFocuser} for a {@code Mouse}.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 *
 * @param <O>  a focus type
 * @see InputFocuser
 * @see MouseLocker
 * @see MouseEvent
 * @see InputOwner
 */
public interface MouseFocuser<O extends InputOwner> extends InputFocuser<O, MouseEvent>, MouseLocker
{
	@Override
	public default Request onScroll(MouseEvent evt)
	{
		Request p = MouseLocker.super.onScroll(evt);
		if(p == Request.PENDING)
		{
			if(Focus() != null)
			{
				MouseHandler hnd = Focus().Handler(Tool());
				if(hnd != null)
				{
					return hnd.onScroll(evt);
				}
			}
		}
		
		return p;
	}
	
	@Override
	public default Request onMove(MouseEvent evt)
	{
		Request p = MouseLocker.super.onMove(evt);
		if(p == Request.PENDING)
		{
			if(Focus() != null)
			{
				MouseHandler hnd = Focus().Handler(Tool());
				if(hnd != null)
				{
					return hnd.onMove(evt);
				}
			}
		}
		
		return p;
	}
}