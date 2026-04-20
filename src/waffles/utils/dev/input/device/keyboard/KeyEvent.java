package waffles.utils.dev.input.device.keyboard;

import waffles.utils.dev.input.InputEvent;
import waffles.utils.dev.input.InputDevice.Tool;

/**
 * A {@code KeyEvent} defines an {@code InputEvent} for a {@code KeyDevice}.
 *
 * @author Waffles
 * @since Apr 13, 2026
 * @version 1.1
 *
 * 
 * @see InputEvent
 */
public class KeyEvent implements InputEvent
{
	private char typed;
	private KeyCode code;
	
	/**
	 * Creates a new {@code KeyEvent}.
	 * 
	 * @param t  a typed character
	 */
	public KeyEvent(char t)
	{
		typed = t;
	}

	/**
	 * Creates a new {@code KeyEvent}.
	 * 
	 * @param c  a key code
	 * 
	 * 
	 * @see KeyCode
	 */
	public KeyEvent(KeyCode c)
	{
		code = c;
	}
	
	
	/**
	 * Returns the {KeyEvent} character.
	 * 
	 * @return  a typed character
	 */
	public char Character()
	{
		return typed;
	}
	
	/**
	 * Returns the {KeyEvent} key code.
	 * 
	 * @return  a key code
	 * 
	 * 
	 * @see KeyCode
	 */
	public KeyCode KeyCode()
	{
		return code;
	}

	
	@Override
	public Tool Tool()
	{
		return Tool.KEYBOARD;
	}
}