package waffles.utils.dev.shaders.scripts.vars.binds.opt;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.vars.binds.Outlet;
import waffles.utils.dev.shaders.scripts.vars.data.SLMatrix;

/**
 * An {@code OPTMatrix} defines a matrix {@code Outlet}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLMatrix
 * @see Outlet
 */
public class OPTMatrix extends Outlet implements SLMatrix
{
	/**
	 * Creates a new {@code OPTMatrix}.
	 * 
	 * @param l  a data label
	 * @param i  a data index
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public OPTMatrix(String l, int i, GFXData d)
	{
		super(SLType.MATRIX, l, i, d);
	}
	
	/**
	 * Creates a new {@code OPTMatrix}.
	 * 
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public OPTMatrix(String l, GFXData d)
	{
		super(SLType.MATRIX, l, d);
	}
}