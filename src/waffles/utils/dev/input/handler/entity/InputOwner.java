package waffles.utils.dev.input.handler.entity;

import waffles.utils.dev.input.InputDevice.Tool;
import waffles.utils.dev.input.handler.InputHandler;

/**
 * An {@code InputOwner} can define an {@code InputHandler} for any {@code Tool}.
 *
 * @author Waffles
 * @since Apr 12, 2026
 * @version 1.1
 */
@FunctionalInterface
public interface InputOwner
{
	/**
	 * Returns a handler for the {@code InputOwner}.
	 * 
	 * @param tool  an input tool
	 * @return  an input handler
	 * 
	 * 
	 * @see InputHandler
	 */
	public abstract <H extends InputHandler<?>> H Handler(Tool tool);
}