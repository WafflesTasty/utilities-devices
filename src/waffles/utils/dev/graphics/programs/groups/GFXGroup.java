package waffles.utils.dev.graphics.programs.groups;

import waffles.utils.dev.graphics.buffers.GFXBuffer;
import waffles.utils.sys.GFXMemory;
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
	public abstract void index(GFXBuffer b);
}