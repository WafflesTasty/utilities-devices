package waffles.utils.dev.gfx.programs.groups.fields;

import waffles.utils.dev.gfx.programs.groups.GFXData;
import waffles.utils.dev.gfx.programs.groups.GFXGroup;
import waffles.utils.dev.gfx.programs.groups.GFXType;
import waffles.utils.dev.memory.GFXMemory;
import waffles.utils.tools.patterns.basic.Activator;

/**
 * A {@code GFXField} defines a data field for a {@code GFXGroup}.
 * 
 * @author Waffles
 * @since Sep 17, 2016
 * @version 1.0
 * 
 * 
 * @param <O>  a data type
 * @see Activator
 * @see GFXMemory
 * @see GFXData
 */
public interface GFXField<O> extends GFXMemory.Data, GFXData, Activator
{	
	/**
	 * A {@code GFXField.Base} implements a basic {@code GFXField}.
	 *
	 * @author Waffles
	 * @since May 28, 2026
	 * @version 1.1
	 *
	 * 
	 * @param <O>  a data type
	 * @see GFXField
	 * @see GFXData
	 */
	public static abstract class Base<O> extends GFXData.Base implements GFXField<O>
	{
		private GFXGroup grp;

		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param g  a data group
		 * @param t  a data type
		 * @param d  a data dimension
		 * 
		 * 
		 * @see GFXType
		 */
		public Base(GFXGroup g, GFXType t, int d)
		{
			this(g, t, d, 1);
		}
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param g  a data group
		 * @param t  a data type
		 * @param d  a data dimension
		 * @param c  a data count
		 * 
		 * 
		 * @see GFXType
		 */
		public Base(GFXGroup g, GFXType t, int d, int c)
		{
			super(t, c, d);
			grp = g;
		}
		
		
		@Override
		public GFXGroup Group()
		{
			return grp;
		}
	}
	
	
	/**
	 * Returns the group of the {@code GFXField}.
	 * 
	 * @return  a data group
	 * 
	 * 
	 * @see GFXGroup
	 */
	public abstract GFXGroup Group();
	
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