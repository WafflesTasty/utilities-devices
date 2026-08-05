package waffles.utils.dev.graphics.programs.shaders.scripts.vars;

import waffles.utils.dev.graphics.programs.groups.GFXData;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLData;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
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
		private SLType type;
		private String label;
		private GFXData data;
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(SLType t, int d, String l)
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
		public Base(SLType t, int c, int d, String l)
		{
			this(t, l, new GFXData.Base(SLType.convert(t), c, d));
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
		public Base(SLType t, String l, GFXData d)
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
		public SLType Type()
		{
			return type;
		}
	}
	
		
	/**
	 * Casts the {@code SLVariable} to a new {@code SLType}.
	 * 
	 * @param type  a data type
	 * @return  a cast declaration string
	 */
	public default String cast(SLType type)
	{
		return cast(type, Dimension());
	}
	
	/**
	 * Casts the {@code SLVariable} to a new {@code SLType}.
	 * 
	 * @param type  a data type
	 * @param dim   a data dimension
	 * @return  a cast declaration string
	 */
	public default String cast(SLType type, int dim)
	{
		String cast = Label();
		if(type == Type())
		{
			if(dim == Dimension())
			{
				return cast;
			}
		}
		
		cast = "(" + cast + ")";
		return SLType.declare(type, dim) + cast;
	}
	
	/**
	 * Casts the {@code SLVariable} to a new {@code SLType}.
	 * 
	 * @param dim   a data dimension
	 * @return  a cast declaration string
	 */
	public default String cast(int dim)
	{
		return cast(Type(), dim);
	}
	
	
	/**
	 * Indexes the {@code SLVariable} as an array.
	 * 
	 * @param idx  an index variable
	 * @return  an indexed string
	 */
	public default String index(SLVariable idx)
	{
		return index(idx.cast(SLType.INTEGER, 1));
	}
	
	/**
	 * Indexes the {@code SLVariable} as an array.
	 * 
	 * @param idx  an index string
	 * @return   an indexed string
	 */
	public default String index(String idx)
	{
		return Label() + "[" + idx + "]";
	}
	
	/**
	 * Indexes the {@code SLVariable} as an array.
	 * 
	 * @param idx  an array index
	 * @return  an indexed string
	 */
	public default String index(int idx)
	{
		return index("" + idx + "");
	}
	
	
	@Override
	public default String declare()
	{
		String dcl = DataType();
		dcl += " " + Label();
		if(Count() > 1)
		{
			dcl += "[" + Count() + "]";
		}
		
		return dcl;
	}
}