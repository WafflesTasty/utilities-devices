package waffles.utils.dev.graphics.programs.shaders.scripts.vars.cons.types;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.cons.Constant;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLMatrix;

/**
 * A {@code CNSMatrix} defines a matrix {@code Constant}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see Constant
 * @see SLMatrix
 */
public class CNSMatrix extends Constant implements SLMatrix
{
	/**
	 * Creates a new {@code CNSMatrix}.
	 * 
	 * @param c  a data count
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public CNSMatrix(int c, int d, String l)
	{
		super(SLType.MATRIX, c, d, l);
	}

	/**
	 * Creates a new {@code CNSMatrix}.
	 * 
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public CNSMatrix(int d, String l)
	{
		this(1, d, l);
	}
}