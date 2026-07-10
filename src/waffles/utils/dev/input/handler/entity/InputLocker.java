package waffles.utils.dev.input.handler.entity;

import waffles.utils.dev.input.InputEvent;
import waffles.utils.dev.input.handler.entity.InputNodal.Handler;

/**
 * An {@code InputLocker} allows input to be locked on to children of an {@code InputNodal}.
 *
 * @author Waffles
 * @since Apr 12, 2026
 * @version 1.1
 *
 * 
 * @param <E>  an event type
 * @see InputNodal
 * @see InputEvent
 */
public abstract class InputLocker<E extends InputEvent> implements InputNodal.Handler<E>
{
	private InputNodal lock, node;
	
	/**
	 * Creates a new {@code InputLocker}.
	 * 
	 * @param n  a nodal entity
	 * 
	 * 
	 * @see InputNodal
	 */
	public InputLocker(InputNodal n)
	{
		node = n;
	}
	
	/**
	 * Changes the lock of the {@code InputLocker}.
	 * 
	 * @param l  a nodal lock
	 * 
	 * 
	 * @see InputNodal
	 */
	public void setLock(InputNodal l)
	{
		lock = l;
	}

	/**
	 * Checks the lock of the {@code InputLocker}.
	 * 
	 * @return  {@code true} if locked
	 */
	public boolean isLocked()
	{
		InputNodal p = node.Parent();
		if(p != null)
		{
			InputLocker<E> l = p.Handler(Tool());
			if(l != null)
			{
				return l.Lock() == this;
			}
		}
		
		return false;
	}
	
	/**
	 * Returns the lock of the {@code InputLocker}.
	 * 
	 * @return  a nodal lock
	 * 
	 * 
	 * @see InputNodal
	 */
	public InputNodal Lock()
	{
		return lock;
	}

	
	@Override
	public boolean onHold(E evt)
	{
		if(Lock() != null)
		{
			InputNodal n = Lock();
			InputLocker<E> h = n.Handler(Tool());
			if(h != null)
			{
				return h.onHold(evt);
			}
		}

		return Handler.super.onHold(evt);
	}

	@Override
	public boolean onDisarm(E evt)
	{
		if(Lock() != null)
		{
			InputNodal n = Lock();
			InputLocker<E> h = n.Handler(Tool());
			if(h != null)
			{
				return h.onDisarm(evt);
			}
		}

		return Handler.super.onDisarm(evt);
	}
	
	@Override
	public boolean onArm(E evt)
	{
		if(Lock() != null)
		{
			InputNodal n = Lock();
			InputLocker<E> h = n.Handler(Tool());
			if(h != null)
			{
				return h.onArm(evt);
			}
		}

		return Handler.super.onArm(evt);
	}
	
	
	@Override
	public void onUpdate(long time)
	{
		if(Lock() != null)
		{
			InputNodal n = Lock();
			InputLocker<E> h = n.Handler(Tool());
			if(h != null)
			{
				h.onUpdate(time);
				return;
			}
		}
		
		Handler.super.onUpdate(time);
	}
	
	@Override
	public InputNodal Entity()
	{
		return node;
	}
}