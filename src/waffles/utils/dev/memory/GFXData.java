package waffles.utils.dev.memory;

import waffles.utils.geom.utilities.Dimensional;
import waffles.utils.tools.patterns.properties.counters.Countable;
import waffles.utils.tools.patterns.properties.counters.Discernible;
import waffles.utils.tools.patterns.properties.counters.data.Data;

/**
 * A {@code GFXData} defines a primitive graphics data chunk.
 *
 * @author Waffles
 * @since May 27, 2026
 * @version 1.1
 *
 * 
 * @see Discernible
 * @see Dimensional
 * @see Countable
 * @see Data
 */
public interface GFXData extends Countable, Data, Discernible, Dimensional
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
		private Type type;
		private int cnt, dim;

		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param d  a data dimension
		 * 
		 * 
		 * @see Type
		 */
		public Base(Type t, int d)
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
		 * @see Type
		 */
		public Base(Type t, int c, int d)
		{
			type = t;
			cnt = c;
			dim = d;
		}
		
		
		@Override
		public Type Type()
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

		@Override
		public int ID()
		{
			return 0;
		}
	}
	
	/**
	 * A {@code GFXData.Type} defines a graphics data type.
	 *
	 * @author Waffles
	 * @since 13 May 2020
	 * @version 1.0
	 */
	public static enum Type
	{
		/**
		 * A 4-byte floating-point type.
		 */
		FLOAT(4),
		/**
		 * An 8-byte floating-point type.
		 */
		DOUBLE(8),
		/**
		 * A 32-bit integer type.
		 */
		INTEGER(4),
		/**
		 * An asset type.
		 */
		ASSET(4);

		
		private int bytes;
		
		private Type(int bytes)
		{
			this.bytes = bytes;
		}
		
		/**
		 * Returns a {@code Type} byte size.
		 * 
		 * @return  a byte size
		 */
		public int ByteSize()
		{
			return bytes;
		}
	}
	
	
	/**
	 * Returns the {@code GFXData} field type.
	 * 
	 * @return  a data type
	 * 
	 * 
	 * @see Type
	 */
	public abstract Type Type();
	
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