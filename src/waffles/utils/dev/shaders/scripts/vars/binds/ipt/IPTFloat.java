package waffles.utils.dev.shaders.scripts.vars.binds.ipt;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.memory.GFXField;
import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.vars.binds.Inlet;
import waffles.utils.dev.shaders.scripts.vars.data.SLFloat;

/**
 * An {@code IPTFloat} defines a floating-point {@code Inlet}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLFloat
 * @see Inlet
 */
public class IPTFloat extends Inlet implements SLFloat
{
	/**
	 * Creates a new {@code IPTFloat}.
	 * 
	 * @param l  a data label
	 * @param i  a data index
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public IPTFloat(String l, int i, GFXData d)
	{
		super(SLType.FLOAT, l, i, d);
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