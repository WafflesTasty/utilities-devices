package waffles.utils.dev.input.handler.locked.keyboard;

import waffles.utils.dev.input.device.keyboard.KeyEvent;
import waffles.utils.dev.input.handler.locked.InputLocker;
import waffles.utils.dev.input.handler.tools.KeyHandler;

/**
 * A {@code KeyLocker} is an {@code InputLocker} for a {@code Keyboard}.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 * 
 * @see InputLocker
 * @see KeyHandler
 * @see KeyEvent
 */
public interface KeyLocker extends InputLocker<KeyEvent>, KeyHandler
{
	@Override
	public default Poll onType(KeyEvent evt)
	{
		if(isLocked())
		{
			return Poll.REJECTED;
		}
		
		return Poll.PENDING;
	}
	
	@Override
	public default Tool Tool()
	{
		return Tool.KEYBOARD;
	}
}