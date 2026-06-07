package waffles.utils.dev.shaders.scripts.vars.binds.ipt;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.memory.GFXField;
import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.vars.binds.Inlet;
import waffles.utils.dev.shaders.scripts.vars.data.SLMatrix;

/**
 * An {@code IPTMatrix} defines a matrix {@code Inlet}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLMatrix
 * @see Inlet
 */
public class IPTMatrix extends Inlet implements SLMatrix
{
	/**
	 * Creates a new {@code IPTMatrix}.
	 * 
	 * @param l  a data label
	 * @param i  a data index
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public IPTMatrix(String l, int i, GFXData d)
	{
		super(SLType.MATRIX, l, i, d);
	}
	
	/**
	 * Creates a new {@code IPTMatrix}.
	 * 
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXField
	 */
	public IPTMatrix(String l, GFXField<?> d)
	{
		super(SLType.MATRIX, l, d);
	}
}