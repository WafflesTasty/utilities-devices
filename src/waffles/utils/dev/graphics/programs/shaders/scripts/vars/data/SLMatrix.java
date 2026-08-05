package waffles.utils.dev.graphics.programs.shaders.scripts.vars.data;

import waffles.utils.dev.graphics.programs.groups.GFXData;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;

/**
 * An {@code SLMatrix} defines a matrix {@code SLVariable}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLVariable
 */
public interface SLMatrix extends SLVariable
{	
	/**
	 * An {@code SLMatrix.Base} implements a basic {@code SLMatrix}.
	 *
	 * @author Waffles
	 * @since May 28, 2026
	 * @version 1.1
	 *
	 * 
	 * @see SLVariable
	 * @see SLMatrix
	 */
	public static class Base extends SLVariable.Base implements SLMatrix
	{		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(int d, String l)
		{
			super(SLType.MATRIX, d, l);
		}
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param l  a data label
		 * @param d  a data source
		 * 
		 * 
		 * @see GFXData
		 */
		public Base(String l, GFXData d)
		{
			super(SLType.MATRIX, l, d);
		}
	}


	@Override
	public default String DataType()
	{
		int dim = Dimension();
		if(dim > 1)
		{
			return "mat" + dim;
		}
		
		return "float";
	}
}