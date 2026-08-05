package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.ipt;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLCouple;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Input;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLFloat;

/**
 * An {@code IPTFloat} defines a floating-point {@code Input}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLFloat
 * @see Input
 */
public class IPTFloat extends Input implements SLFloat
{
	/**
	 * Creates a new {@code IPTFloat}.
	 * 
	 * @param cpl  a data couple
	 * @param idx  a data index
	 * 
	 * 
	 * @see SLCouple
	 */
	public IPTFloat(SLCouple cpl, int idx)
	{
		super(cpl, idx);
	}
	
	/**
	 * Creates a new {@code IPTFloat}.
	 * 
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXField
	 */
	public IPTFloat(String l, GFXField<?> d)
	{
		super(SLType.FLOAT, l, d);
	}
}