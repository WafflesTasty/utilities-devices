package waffles.utils.dev.memory;

import waffles.utils.sys._depr.ValueType;
import waffles.utils.sys.memory.GFXMemory;

/**
 * A {@code GFXField} defines a data field for a {@code GFXGroup}.
 * 
 * @author Waffles
 * @since Sep 17, 2016
 * @version 1.0
 * 
 * 
 * @param <O>  a data type
 * @see GFXData
 */
public interface GFXField<O> extends GFXData, GFXMemory.Data, ValueType
{	
	/**
	 * Changes the value of the {@code GFXField}.
	 * 
	 * @param idx  an array index
	 * @param vals  a value array
	 */
	public abstract void set(int idx, O... vals);
	
	/**
	 * Changes the value of the {@code GFXField}.
	 * 
	 * @param vals  a value array
	 */
	public default void set(O... vals)
	{
		set(0, vals);
	}
}