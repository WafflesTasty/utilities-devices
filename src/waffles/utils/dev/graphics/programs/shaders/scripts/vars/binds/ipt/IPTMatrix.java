package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.ipt;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLCouple;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Input;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLMatrix;

/**
 * An {@code IPTMatrix} defines a matrix {@code Input}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLMatrix
 * @see Input
 */
public class IPTMatrix extends Input implements SLMatrix
{	
	/**
	 * Creates a new {@code IPTMatrix}.
	 * 
	 * @param cpl  a data couple
	 * @param idx  a data index
	 * 
	 * 
	 * @see SLCouple
	 */
	public IPTMatrix(SLCouple cpl, int idx)
	{
		super(cpl, idx);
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