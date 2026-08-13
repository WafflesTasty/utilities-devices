package waffles.utils.dev.input.handler.locked;

import waffles.utils.dev.input.InputEvent;
import waffles.utils.dev.input.handler.InputHandler;
import waffles.utils.dev.input.handler.InputOwner;
import waffles.utils.dev.utilities.Focusable;
import waffles.utils.lang.utilities.enums.Request;

/**
 * An {@code InputFocuser} can direct its input to its {@link #Focus()}.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 *
 * @param <O>  a focus type
 * @param <E>  an event type
 * @see InputLocker
 * @see InputEvent
 * @see Focusable
 */
public interface InputFocuser<O extends InputOwner, E extends InputEvent> extends Focusable<O>, InputLocker<E>
{
	@Override
	public default Request onHold(E evt)
	{
		Request p = InputLocker.super.onHold(evt);
		if(p == Request.PENDING)
		{
			if(Focus() != null)
			{
				InputHandler<E> hnd = Focus().Handler(Tool());
				if(hnd != null)
				{
					return hnd.onHold(evt);
				}
			}
		}
		
		return p;
	}
	
	@Override
	public default Request onDisarm(E evt)
	{
		Request p = InputLocker.super.onDisarm(evt);
		if(p == Request.PENDING)
		{
			if(Focus() != null)
			{
				InputHandler<E> hnd = Focus().Handler(Tool());
				if(hnd != null)
				{
					return hnd.onDisarm(evt);
				}
			}
		}
		
		return p;
	}
	
	@Override
	public default Request onArm(E evt)
	{
		Request p = InputLocker.super.onArm(evt);
		if(p == Request.PENDING)
		{
			if(Focus() != null)
			{
				InputHandler<E> hnd = Focus().Handler(Tool());
				if(hnd != null)
				{
					return hnd.onArm(evt);
				}
			}
		}
		
		return p;
	}
}
