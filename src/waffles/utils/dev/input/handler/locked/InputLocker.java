package waffles.utils.dev.input.handler.locked;

import waffles.utils.dev.input.InputEvent;
import waffles.utils.dev.input.handler.InputHandler;
import waffles.utils.dev.utilities.Lockable;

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
	public default Poll onHold(E evt)
	{
		if(isLocked())
		{
			return Poll.REJECTED;
		}
		
		return Poll.PENDING;
	}
	
	@Override
	public default Poll onDisarm(E evt)
	{
		if(isLocked())
		{
			return Poll.REJECTED;
		}
		
		return Poll.PENDING;
	}
		
	@Override
	public default Poll onArm(E evt)
	{
		if(isLocked())
		{
			return Poll.REJECTED;
		}
		
		return Poll.PENDING;
	}
}
