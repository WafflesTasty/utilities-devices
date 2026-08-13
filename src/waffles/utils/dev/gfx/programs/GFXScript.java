package waffles.utils.dev.gfx.programs;

import waffles.utils.dev.memory.GFXMemory;
import waffles.utils.tools.patterns.properties.values.Sourced;

/**
 * A {@code GFXScript} defines a {{@link #Source()} for shading language scripts.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.0
 * 
 * 
 * @see GFXMemory
 * @see Sourced
 */
public interface GFXScript extends GFXMemory.Data, Sourced<String>
{
	/**
	 * Returns a {@code GFXScript} error message.
	 * 
	 * @return  an error message
	 */
	public abstract String ErrorMessage();
}