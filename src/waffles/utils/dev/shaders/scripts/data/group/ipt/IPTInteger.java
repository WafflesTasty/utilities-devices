package waffles.utils.dev.shaders.scripts.data.group.ipt;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.memory.GFXField;
import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.data.group.Inlet;
import waffles.utils.dev.shaders.scripts.vars.data.SLInteger;

/**
 * An {@code IPTInteger} defines an integer {@code Inlet}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLInteger
 * @see Inlet
 */
public class IPTInteger extends Inlet implements SLInteger
{
	/**
	 * Creates a new {@code IPTInteger}.
	 * 
	 * @param l  a data label
	 * @param i  a data index
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public IPTInteger(String l, int i, GFXData d)
	{
		super(SLType.INTEGER, l, i, d);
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