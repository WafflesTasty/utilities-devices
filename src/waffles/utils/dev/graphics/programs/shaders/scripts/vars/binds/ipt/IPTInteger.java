package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.ipt;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLCouple;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Input;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLInteger;

/**
 * An {@code IPTInteger} defines an integer {@code Input}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLInteger
 * @see Input
 */
public class IPTInteger extends Input implements SLInteger
{
	/**
	 * Creates a new {@code IPTInteger}.
	 * 
	 * @param cpl  a data couple
	 * @param idx  a data index
	 * 
	 * 
	 * @see SLCouple
	 */
	public IPTInteger(SLCouple cpl, int idx)
	{
		super(cpl, idx);
	}
	
	/**
	 * Creates a new {@code IPTInteger}.
	 * 
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXField
	 */
	public IPTInteger(String l, GFXField<?> d)
	{
		super(SLType.INTEGER, l, d);
	}
}