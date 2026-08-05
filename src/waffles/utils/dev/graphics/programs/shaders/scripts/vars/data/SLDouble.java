package waffles.utils.dev.graphics.programs.shaders.scripts.vars.data;

import waffles.utils.dev.graphics.programs.groups.GFXData;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVector;

/**
 * An {@code SLDouble} defines a double-precision {@code SLVector}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLVector
 */
public interface SLDouble extends SLVector<Double>
{	
	/**
	 * An {@code SLDouble.Base} implements a basic {@code SLDouble}.
	 *
	 * @author Waffles
	 * @since May 28, 2026
	 * @version 1.1
	 *
	 * 
	 * @see SLVariable
	 * @see SLDouble
	 */
	public static class Base extends SLVariable.Base implements SLDouble
	{		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(int d, String l)
		{
			super(SLType.DOUBLE, d, l);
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
			super(SLType.DOUBLE, l, d);
		}
	}
	
	
	/**
	 * Completes the vector to a new {@code SLDouble}.
	 * 
	 * @param w  a fourth coordinate
	 * @return   a completion string
	 */
	public default String complete(double w)
	{		
		return complete(0d, 0d, 0d, w);
	}
	
	
	@Override
	public default String DataType()
	{
		int dim = Dimension();
		if(dim > 1)
		{
			return "dvec" + dim;
		}
		
		return "double";
	}
}