package waffles.utils.dev.shaders.scripts.vars.group;

import waffles.utils.dev.shaders.scripts.vars.SLBinding;
import waffles.utils.sys._depr.Variable;
import waffles.utils.sys.memory.groups.GFXGlobal;

/**
 * A {@code Uniform} defines a global {@code SLBinding} for shaders.
 *
 * @author Waffles
 * @since 08 Jun 2025
 * @version 1.1
 *
 * 
 * @see SLVariable
 * @see SLBinding
 */
public class Uniform extends Variable.Base implements SLBinding
{	
	/**
	 * Creates a new {@code Uniform}.
	 * 
	 * @param t  a data type
	 * @param l  a data label
	 * @param s  a data source
	 * 
	 * 
	 * @see GFXGlobal
	 */
	public Uniform(Type t, String l, GFXGlobal<?> s)
	{
		super(t, l, s);
	}

	
	@Override
	public String declare()
	{
		return "uniform " + super.declare();
	}
	
	@Override
	public String Label()
	{
		return "u_" + super.Label();
	}
	
	@Override
	public long Index()
	{
		return ID();
	}
}