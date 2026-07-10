package waffles.utils.dev.graphics.programs.groups;

import waffles.utils.geom.utilities.Dimensional;
import waffles.utils.tools.patterns.properties.Countable;
import waffles.utils.tools.patterns.properties.counters.data.Data;

/**
 * A {@code GFXData} defines a primitive graphics data chunk.
 *
 * @author Waffles
 * @since May 27, 2026
 * @version 1.1
 *
 * 
 * @see Dimensional
 * @see Countable
 * @see Data
 */
public interface GFXData extends Countable, Data, Dimensional
{
	/**
	 * A {@code GFXData.Base} implements a basic {@code GFXData}.
	 *
	 * @author Waffles
	 * @since May 28, 2026
	 * @version 1.1
	 *
	 * 
	 * @see GFXData
	 */
	public static class Base implements GFXData
	{
		private GFXType type;
		private int cnt, dim;

		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param d  a data dimension
		 * 
		 * 
		 * @see GFXType
		 */
		public Base(GFXType t, int d)
		{
			this(t, 1, d);
		}
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param c  a data count
		 * @param d  a data dimension
		 * 
		 * 
		 * @see GFXType
		 */
		public Base(GFXType t, int c, int d)
		{
			type = t;
			cnt = c;
			dim = d;
		}
		
		
		@Override
		public GFXType Type()
		{
			return type;
		}
		
		@Override
		public int Dimension()
		{
			return dim;
		}

		@Override
		public int Count()
		{
			return cnt;
		}
	}
	
	
	/**
	 * Returns the {@code GFXData} field type.
	 * 
	 * @return  a data type
	 * 
	 * 
	 * @see GFXType
	 */
	public abstract GFXType Type();
	
	/**
	 * Returns the {@code GFXData} field size.
	 * 
	 * @return  a field size
	 */
	public default int FieldSize()
	{
		return Dimension() * Type().ByteSize();
	}
	
	/**
	 * Returns the {@code GFXData} data size.
	 * 
	 * @return  a data size
	 */
	@Override
	public default int DataSize()
	{
		return Count() * FieldSize();
	}
}