package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLBinding;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;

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
public class Uniform extends SLVariable.Base implements SLBinding
{	
	/**
	 * Creates a new {@code Uniform}.
	 * 
	 * @param t  a data type
	 * @param l  a data label
	 * @param s  a data source
	 * 
	 * 
	 * @see GFXField
	 * @see SLType
	 */
	public Uniform(SLType t, String l, GFXField<?> s)
	{
		super(t, l, s);
	}

	
	@Override
	public GFXField<?> Field()
	{
		return (GFXField<?>) super.Field();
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
	public int ID()
	{
		return Field().ID();
	}
}