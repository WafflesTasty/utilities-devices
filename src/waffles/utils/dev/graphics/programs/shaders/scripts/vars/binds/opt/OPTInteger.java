package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.opt;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLCouple;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Output;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLInteger;

/**
 * An {@code OPTInteger} defines an integer {@code Output}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLInteger
 * @see Output
 */
public class OPTInteger extends Output implements SLInteger
{
	/**
	 * Creates a new {@code OPTInteger}.
	 * 
	 * @param cpl  a data couple
	 * @param idx  a data index
	 * 
	 * 
	 * @see SLCouple
	 */
	public OPTInteger(SLCouple cpl, int idx)
	{
		super(cpl, idx);
	}
	
	/**
	 * Creates a new {@code OPTInteger}.
	 * 
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXField
	 */
	public OPTInteger(String l, GFXField<?> d)
	{
		super(SLType.INTEGER, l, d);
	}
}