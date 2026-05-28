package waffles.utils.dev.shaders.scripts.vars;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.shaders.scripts.SLData;
import waffles.utils.lang.utilities.patterns.Labelled;

/**
 * An {@code SLVariable} defines {@code SLData} with a {@link #Label()}.
 *
 * @author Waffles
 * @since May 27, 2026
 * @version 1.1
 *
 * 
 * @see Labelled
 * @see SLData
 */
public interface SLVariable extends SLData, Labelled
{
	/**
	 * An {@code SLVariable.Base} implements a basic {@code SLVariable}.
	 *
	 * @author Waffles
	 * @since May 28, 2026
	 * @version 1.1
	 *
	 * 
	 * @see SLVariable
	 */
	public static class Base implements SLVariable
	{
		private Type type;
		private String label;
		private GFXData data;
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(Type t, int d, String l)
		{
			this(t, 1, d, l);
		}
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param c  a data count
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(Type t, int c, int d, String l)
		{
			this(t, l, new GFXData.Base(SLData.convert(t), c, d));
		}
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param l  a data label
		 * @param d  a data source
		 * 
		 * 
		 * @see GFXData
		 */
		public Base(Type t, String l, GFXData d)
		{
			data = d;
			label = l;
			type = t;
		}

		
		@Override
		public GFXData Field()
		{
			return data;
		}

		@Override
		public String Label()
		{
			return label;
		}
		
		@Override
		public Type Type()
		{
			return type;
		}
	}
	
	
	/**
	 * Casts the {@code SLBinding} to a new {@code Type}.
	 * 
	 * @param dim   a data dimension
	 * @return  a cast declaration string
	 */
	public default String cast(int dim)
	{
		return cast(Type(), dim);
	}
	
	/**
	 * Casts the {@code SLBinding} to a new {@code Type}.
	 * 
	 * @param type  a data type
	 * @param dim   a data dimension
	 * @return  a cast declaration string
	 */
	public default String cast(Type type, int dim)
	{
		return SLData.declare(type, dim) + "(" + Label() + ")";
	}
	
	/**
	 * Casts the {@code SLBinding} to a new {@code Type}.
	 * 
	 * @param type  a data type
	 * @return  a cast declaration string
	 */
	public default String cast(Type type)
	{
		return cast(type, Dimension());
	}
	
	
	@Override
	public default String declare()
	{
		String dcl = SLData.super.declare();
		dcl += " " + Label();
		if(Count() > 1)
		{
			dcl += "[" + Count() + "]";
		}
		
		return dcl;
	}
}