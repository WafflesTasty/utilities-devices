package waffles.utils.dev.graphics.buffers.link;

import waffles.utils.tools.patterns.properties.Countable;

/**
 * A {@code BufferAccess} defines data access for a {@code GFXBuffer}.
 *
 * @author Waffles
 * @since 15 Mar 2025
 * @version 1.1
 */
public class BufferAccess implements Countable
{
	/**
	 * An {@code Operand} defines a {@code BufferAccess} operand.
	 * 
	 * @author Waffles
	 * @since Sep 12, 2016
	 * @version 1.0
	 */
	public static enum Operand
	{
		/**
		 * A buffer used for copy operations.
		 */
		COPY_WRITE,
		/**
		 * A buffer used for write operations.
		 */
		READ_WRITE,
		/**
		 * A buffer used for read operations.
		 */
		READ_ONLY;
	}
	
	/**
	 * A {@code Modus} defines a {@code BufferAccess} mode.
	 *
	 * @author Waffles
	 * @since Jun 22, 2026
	 * @version 1.1
	 */
	public static enum Modus
	{
		/**
		 * Access to a subset buffer.
		 */
		SUBSET,
		/**
		 * Access to a full buffer.
		 */
		FULL;
	}
	
	
	private Modus modus;
	private Operand operand;
	private int offset, count;
	
	/**
	 * Creates a new {@code BufferAccess}.
	 * 
	 * @param cnt  a buffer count
	 */
	public BufferAccess(int cnt)
	{
		this(Operand.READ_WRITE, cnt);
	}
		
	/**
	 * Creates a new {@code BufferAccess}.
	 * 
	 * @param ops  a buffer operation
	 * @param cnt  a buffer count
	 * 
	 * 
	 * @see Operand
	 */
	public BufferAccess(Operand ops, int cnt)
	{
		this(ops, 0, cnt);
	}
	
	/**
	 * Creates a new {@code BufferAccess}.
	 * 
	 * @param ops  a buffer operation
	 * @param ofs  a buffer offset
	 * @param cnt  a buffer count
	 * 
	 * 
	 * @see Operand
	 */
	public BufferAccess(Operand ops, int ofs, int cnt)
	{
		modus = Modus.SUBSET;
		
		operand = ops;
		offset = ofs;
		count = cnt;
	}

	/**
	 * Creates a new {@code BufferAccess}.
	 * 
	 * @param ops  a buffer operation
	 * 
	 * 
	 * @see Operand
	 */
	public BufferAccess(Operand ops)
	{
		modus = Modus.FULL;
		operand = ops;
	}
	
	
	/**
	 * Returns a {@code GFXAccess} operand.
	 * 
	 * @return  a buffer operand
	 * 
	 * 
	 * @see Operand
	 */
	public Operand Operand()
	{
		return operand;
	}
	
	/**
	 * Returns a {@code GFXAccess} modus.
	 * 
	 * @return  a buffer modus
	 * 
	 * 
	 * @see Modus
	 */
	public Modus Modus()
	{
		return modus;
	}
	
	/**
	 * Returns a {@code GFXAccess} offset.
	 * 
	 * @return  a buffer offset
	 */
	public int Offset()
	{
		return offset;
	}

	/**
	 * Returns a {@code GFXAccess} count.
	 * 
	 * @return  a buffer count
	 */
	@Override
	public int Count()
	{
		return count;
	}
}
