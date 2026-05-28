package waffles.utils.dev.shaders.scripts.vars.group.ipt;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.shaders.scripts.vars.SLVector;
import waffles.utils.dev.shaders.scripts.vars.group.Inlet;

/**
 * A {@code IPTVector} defines an {@code Inlet} for vectors.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLVector
 * @see Inlet
 */
public class IPTVector extends Inlet implements SLVector
{
	/**
	 * Creates a new {@code IPTVector}.
	 * 
	 * @param l  a data label
	 * @param i  a data index
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public IPTVector(String l, int i, GFXData d)
	{
		super(Type.FLOAT, l, i, d);
	}
	
	/**
	 * Creates a new {@code IPTVector}.
	 * 
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public IPTVector(String l, GFXData d)
	{
		super(Type.FLOAT, l, d);
	}
}