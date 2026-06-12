package waffles.utils.dev.shaders.groups;

/**
 * A {@code GFXType} defines a primitive graphics data type.
 *
 * @author Waffles
 * @since 13 May 2020
 * @version 1.0
 */
public enum GFXType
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
	
	private GFXType(int bytes)
	{
		this.bytes = bytes;
	}
	
	/**
	 * Returns a {@code GFXType} byte size.
	 * 
	 * @return  a byte size
	 */
	public int ByteSize()
	{
		return bytes;
	}
}