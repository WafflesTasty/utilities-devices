package waffles.utils.dev.graphics.shaders.groups.programs;

import waffles.utils.sys.memory.GFXMemory;
import waffles.utils.tools.patterns.properties.values.Sourced;

/**
 * A {@code GFXSource} defines a {{@link #Source()} for shading language scripts.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.0
 * 
 * 
 * @see GFXMemory
 * @see Sourced
 */
public interface GFXSource extends GFXMemory.Data, Sourced<String>
{
	/**
	 * Returns a {@code GFXSource} error message.
	 * 
	 * @return  an error message
	 */
	public abstract String ErrorMessage();
}