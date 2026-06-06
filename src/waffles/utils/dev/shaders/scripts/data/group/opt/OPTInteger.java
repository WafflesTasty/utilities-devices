package waffles.utils.dev.shaders.scripts.data.group.opt;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.data.group.Outlet;
import waffles.utils.dev.shaders.scripts.vars.data.SLInteger;

/**
 * An {@code OPTInteger} defines an integer {@code Outlet}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLInteger
 * @see Outlet
 */
public class OPTInteger extends Outlet implements SLInteger
{
	/**
	 * Creates a new {@code OPTInteger}.
	 * 
	 * @param l  a data label
	 * @param i  a data index
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public OPTInteger(String l, int i, GFXData d)
	{
		super(SLType.INTEGER, l, i, d);
	}
	
	/**
	 * Creates a new {@code OPTInteger}.
	 * 
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public OPTInteger(String l, GFXData d)
	{
		super(SLType.INTEGER, l, d);
	}
}