package waffles.utils.dev.graphics.programs.shaders.scripts.vars.cons;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;

/**
 * A {@code Constant} defines a constant {@code SLVariable} for shaders.
 *
 * @author Waffles
 * @since 08 Jun 2025
 * @version 1.1
 *
 * 
 * @see SLVariable
 */
public class Constant extends SLVariable.Base
{		
//	public static final Constant PI 
	
	
	/**
	 * Creates a new {@code Constant}.
	 * 
	 * @param t  a data type
	 * @param c  a data count
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public Constant(SLType t, int c, int d, String l)
	{
		super(t, c, d, l);
	}

	/**
	 * Creates a new {@code Constant}.
	 * 
	 * @param t  a data type
	 * @param d  a data dimension
	 * @param l  a data label
	 */
	public Constant(SLType t, int d, String l)
	{
		this(t, 1, d, l);
	}
	
	
	@Override
	public String declare()
	{
		return "const " + super.declare();
	}
}