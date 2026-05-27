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
	 * A {@code GFXData.Type} defines a primitive graphics data type.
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
	 * Returns the {@code GFXData} type.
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