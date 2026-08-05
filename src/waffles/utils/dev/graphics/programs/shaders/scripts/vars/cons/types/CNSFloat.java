package waffles.utils.dev.graphics.programs.shaders.scripts.vars.cons.types;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.cons.Constant;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLFloat;

/**
 * A {@code CNSFloat} defines a floating-point {@code Constant}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see Constant
 * @see SLFloat
 */
public class CNSFloat extends Constant implements SLFloat
{
	/**
	 * Creates a new {@code CNSFloat}.
	 * 
	 * @param c  a data count
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public CNSFloat(int c, int d, String l)
	{
		super(SLType.FLOAT, c, d, l);
	}

	/**
	 * Creates a new {@code CNSFloat}.
	 * 
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public CNSFloat(int d, String l)
	{
		this(1, d, l);
	}
}