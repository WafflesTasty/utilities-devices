package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.opt;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLCouple;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Output;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLMatrix;

/**
 * An {@code OPTMatrix} defines a matrix {@code Output}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLMatrix
 * @see Output
 */
public class OPTMatrix extends Output implements SLMatrix
{
	/**
	 * Creates a new {@code OPTMatrix}.
	 * 
	 * @param cpl  a data couple
	 * @param idx  a data index
	 * 
	 * 
	 * @see SLCouple
	 */
	public OPTMatrix(SLCouple cpl, int idx)
	{
		super(cpl, idx);
	}
	
	/**
	 * Creates a new {@code OPTMatrix}.
	 * 
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXField
	 */
	public OPTMatrix(String l, GFXField<?> d)
	{
		super(SLType.MATRIX, l, d);
	}
}