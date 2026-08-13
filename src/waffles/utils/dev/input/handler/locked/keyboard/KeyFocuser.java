package waffles.utils.dev.input.handler.locked.keyboard;

import waffles.utils.dev.input.device.keyboard.KeyEvent;
import waffles.utils.dev.input.handler.InputOwner;
import waffles.utils.dev.input.handler.locked.InputFocuser;
import waffles.utils.dev.input.handler.tools.KeyHandler;
import waffles.utils.lang.utilities.enums.Request;

/**
 * A {@code KeyFocuser} is an {@code InputFocuser} for a {@code Keyboard}.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 *
 * @param <O>  a focus type
 * @see InputFocuser
 * @see InputOwner
 * @see KeyLocker
 * @see KeyEvent
 */
public interface KeyFocuser<O extends InputOwner> extends InputFocuser<O, KeyEvent>, KeyLocker
{
	@Override
	public default Request onType(KeyEvent evt)
	{
		Request p = KeyLocker.super.onType(evt);
		if(p == Request.PENDING)
		{
			if(Focus() != null)
			{
				KeyHandler hnd = Focus().Handler(Tool());
				if(hnd != null)
				{
					return hnd.onType(evt);
				}
			}
		}
		
		return p;
	}
}