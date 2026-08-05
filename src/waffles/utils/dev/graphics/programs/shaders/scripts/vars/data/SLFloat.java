package waffles.utils.dev.graphics.programs.shaders.scripts.vars.data;

import waffles.utils.dev.graphics.programs.groups.GFXData;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVector;

/**
 * An {@code SLFloat} defines a floating-point {@code SLVector}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLVector
 */
public interface SLFloat extends SLVector<Float>
{	
	/**
	 * An {@code SLFloat.Base} implements a basic {@code SLFloat}.
	 *
	 * @author Waffles
	 * @since May 28, 2026
	 * @version 1.1
	 *
	 * 
	 * @see SLVariable
	 * @see SLFloat
	 */
	public static class Base extends SLVariable.Base implements SLFloat
	{		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(int d, String l)
		{
			super(SLType.FLOAT, d, l);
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
			super(SLType.FLOAT, l, d);
		}
	}
	
	
	/**
	 * Completes the vector to a new {@code SLFloat}.
	 * 
	 * @param w  a fourth coordinate
	 * @return   a completion string
	 */
	public default String complete(float w)
	{		
		return complete(0f, 0f, 0f, w);
	}
	
	
	@Override
	public default String DataType()
	{
		int dim = Dimension();
		if(dim > 1)
		{
			return "vec" + dim;
		}
		
		return "float";
	}
}