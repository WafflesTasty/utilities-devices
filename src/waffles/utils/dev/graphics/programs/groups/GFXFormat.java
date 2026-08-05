package waffles.utils.dev.graphics.programs.groups;

import waffles.utils.dev.graphics.buffers.GFXBuffer;
import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.sys.GFXMemory;
import waffles.utils.tools.patterns.properties.Countable;

/**
 * A {@code GFXFormat} defines a single {@code GFXField} sequence.
 * A {@code GFXBuffer} can be attached to the format which allows
 * the buffer to adopt the same structure as the format.
 * 
 * @author Waffles
 * @since Sep 8, 2016
 * @version 1.0
 * 
 * 
 * @see Countable
 * @see GFXMemory
 */
public interface GFXFormat extends GFXMemory.Data, Countable
{		
	/**
	 * Attaches a buffer to the {@code GFXFormat}.
	 * 
	 * @param bfr  a data buffer
	 * 
	 * 
	 * @see GFXBuffer
	 */
	public abstract void attach(GFXBuffer bfr);

	/**
	 * Adds a field to the {@code GFXFormat}.
	 * 
	 * @param fld  a data field
	 * 
	 * 
	 * @see GFXField
	 */
	public abstract void add(GFXField<?> fld);
}