package waffles.utils.dev.graphics.programs.shaders.scripts.vars.cons.types;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.cons.Constant;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLDouble;

/**
 * A {@code CNSDouble} defines a double-precision {@code Constant}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see Constant
 * @see SLDouble
 */
public class CNSDouble extends Constant implements SLDouble
{
	/**
	 * Creates a new {@code CNSDouble}.
	 * 
	 * @param c  a data count
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public CNSDouble(int c, int d, String l)
	{
		super(SLType.DOUBLE, c, d, l);
	}

	/**
	 * Creates a new {@code CNSDouble}.
	 * 
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public CNSDouble(int d, String l)
	{
		this(1, d, l);
	}
}