package waffles.utils.dev.shaders.groups;

import waffles.utils.sys.memory.GFXMemory;
import waffles.utils.sys.memory.buffer.GFXBuffer;
import waffles.utils.tools.patterns.basic.Activator;

/**
 * A {@code GFXGroup} defines a vertex data group for a {@code GFXProgram}.
 * 
 * @author Waffles
 * @since Sep 8, 2016
 * @version 1.0
 * 
 * 
 * @see GFXMemory
 * @see Activator
 */
public interface GFXGroup extends GFXMemory.Data, Activator
{		
	/**
	 * Changes the {@code IndexBuffer}.
	 * 
	 * @param b  an index buffer
	 * 
	 * 
	 * @see GFXBuffer
	 */
	public abstract void setIndex(GFXBuffer b);
}