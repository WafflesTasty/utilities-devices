package waffles.utils.dev.input.handler.keyboard.nodal;

import java.util.EnumSet;

import waffles.utils.dev.input.device.keyboard.KeyCode;
import waffles.utils.dev.input.device.keyboard.KeyEvent;
import waffles.utils.dev.input.handler.entity.InputLocker;
import waffles.utils.dev.input.handler.entity.InputNodal;
import waffles.utils.dev.input.handler.keyboard.nodal.KeyNodal.Handler;

/**
 * A {@code KeyLocker} defines an {@code InputLocker} for a {@code KeyDevice}.
 *
 * @author Waffles
 * @since Apr 14, 2026
 * @version 1.1
 *
 * 
 * @see InputLocker
 * @see KeyEvent
 * @see KeyNodal
 */
public class KeyLocker extends InputLocker<KeyEvent> implements KeyNodal.Handler
{
	private EnumSet<KeyCode> held;
	
	/**
	 * Creates a new {@code KeyLocker}.
	 * 
	 * @param n  a nodal entity
	 * 
	 * 
	 * @see KeyNodal
	 */
	public KeyLocker(KeyNodal n)
	{
		super(n); held = EnumSet.noneOf(KeyCode.class);
	}

	
	@Override
	public boolean onArm(KeyEvent evt)
	{
		if(super.onArm(evt))
		{
			return true;
		}

		KeyCode c = evt.KeyCode();
		held.add(c); return false;
	}
			
	@Override
	public boolean onDisarm(KeyEvent evt)
	{
		if(super.onDisarm(evt))
		{
			return true;
		}

		KeyCode c = evt.KeyCode();
		held.remove(c);	return false;
	}
		
	@Override
	public boolean onType(KeyEvent evt)
	{
		if(Lock() != null)
		{
			InputNodal n = Lock();
			KeyLocker h = n.Handler(Tool());
			if(h != null)
			{
				return h.onType(evt);
			}
		}

		return Handler.super.onType(evt);
	}
	
	
	@Override
	public boolean isArmed(KeyCode c)
	{
		return held.contains(c);
	}
	
	@Override
	public KeyNodal Entity()
	{
		return (KeyNodal) super.Entity();
	}
	
	@Override
	public Tool Tool()
	{
		return Tool.KEYBOARD;
	}
}