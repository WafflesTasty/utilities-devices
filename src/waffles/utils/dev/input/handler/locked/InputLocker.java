package waffles.utils.dev.input.handler.locked;

import waffles.utils.dev.input.InputEvent;
import waffles.utils.dev.input.handler.InputHandler;
import waffles.utils.dev.utilities.Lockable;
import waffles.utils.lang.utilities.enums.Request;

/**
 * An {@code InputLocker} denies input when it {@link #isLocked()}.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 *
 * @param <E>  an event type
 * @see InputHandler
 * @see Lockable
 */
public interface InputLocker<E extends InputEvent> extends Lockable, InputHandler<E>
{	
	@Override
	public default Request onHold(E evt)
	{
		if(isLocked())
		{
			return Request.REJECTED;
		}
		
		return Request.PENDING;
	}
	
	@Override
	public default Request onDisarm(E evt)
	{
		if(isLocked())
		{
			return Request.REJECTED;
		}
		
		return Request.PENDING;
	}
		
	@Override
	public default Request onArm(E evt)
	{
		if(isLocked())
		{
			return Request.REJECTED;
		}
		
		return Request.PENDING;
	}
}
