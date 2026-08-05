package waffles.utils.dev.graphics.programs.shaders.scripts.vars.data;

import waffles.utils.dev.graphics.programs.groups.GFXData;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVector;

/**
 * An {@code SLInteger} defines an integer {@code SLVector}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLVector
 */
public interface SLInteger extends SLVector<Integer>
{	
	/**
	 * An {@code SLInteger.Base} implements a basic {@code SLInteger}.
	 *
	 * @author Waffles
	 * @since May 28, 2026
	 * @version 1.1
	 *
	 * 
	 * @see SLVariable
	 * @see SLInteger
	 */
	public static class Base extends SLVariable.Base implements SLInteger
	{		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(int d, String l)
		{
			super(SLType.INTEGER, d, l);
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
			super(SLType.INTEGER, l, d);
		}
	}
	
	
	/**
	 * Completes the vector to a new {@code SLInteger}.
	 * 
	 * @param w  a fourth coordinate
	 * @return   a completion string
	 */
	public default String complete(int w)
	{		
		return complete(0, 0, 0, w);
	}
	
	
	@Override
	public default String DataType()
	{
		int dim = Dimension();
		if(dim > 1)
		{
			return "ivec" + dim;
		}
		
		return "int";
	}
}