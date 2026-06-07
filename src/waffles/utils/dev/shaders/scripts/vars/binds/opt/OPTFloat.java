package waffles.utils.dev.shaders.scripts.vars.binds.opt;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.vars.binds.Outlet;
import waffles.utils.dev.shaders.scripts.vars.data.SLFloat;

/**
 * An {@code OPTFloat} defines a floating-point {@code Outlet}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLFloat
 * @see Outlet
 */
public class OPTFloat extends Outlet implements SLFloat
{
	/**
	 * Creates a new {@code OPTFloat}.
	 * 
	 * @param l  a data label
	 * @param i  a data index
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public OPTFloat(String l, int i, GFXData d)
	{
		super(SLType.FLOAT, l, i, d);
	}
	
	/**
	 * Creates a new {@code OPTFloat}.
	 * 
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public OPTFloat(String l, GFXData d)
	{
		super(SLType.FLOAT, l, d);
	}
}