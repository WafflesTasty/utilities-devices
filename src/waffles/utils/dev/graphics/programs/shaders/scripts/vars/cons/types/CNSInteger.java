package waffles.utils.dev.graphics.programs.shaders.scripts.vars.cons.types;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.cons.Constant;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLInteger;

/**
 * A {@code CNSInteger} defines an integer {@code Constant}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLInteger
 * @see Constant
 */
public class CNSInteger extends Constant implements SLInteger
{
	/**
	 * Creates a new {@code CNSInteger}.
	 * 
	 * @param c  a data count
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public CNSInteger(int c, int d, String l)
	{
		super(SLType.INTEGER, c, d, l);
	}

	/**
	 * Creates a new {@code CNSInteger}.
	 * 
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public CNSInteger(int d, String l)
	{
		this(1, d, l);
	}
}