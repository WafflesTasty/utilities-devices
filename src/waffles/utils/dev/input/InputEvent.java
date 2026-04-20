package waffles.utils.dev.input;

import waffles.utils.dev.input.InputDevice.Tool;

/**
 * An {@code InputEvent} defines an event generated from an {@code InputDevice}.
 *
 * @author Waffles
 * @since Apr 12, 2026
 * @version 1.1
 */
@FunctionalInterface
public interface InputEvent
{
	/**
	 * Returns the {@code Tool} of the event.
	 * 
	 * @return  an input tool
	 * 
	 * 
	 * @see Tool
	 */
	public abstract Tool Tool();
}