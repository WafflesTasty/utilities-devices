package waffles.utils.dev.shaders.scripts.vars;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.shaders.scripts.SLData;
import waffles.utils.dev.utilities.scripts.ScriptError;

/**
 * An {@code SLVector} defines an {@code SLVariable} as a vector.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLVariable
 */
public interface SLVector extends SLVariable
{	
	/**
	 * Defines a maximum {@code SLVector} dimension.
	 */
	public static final int MAX_DIM = 4;
	
	/**
	 * A {@code SLVector.Base} implements a basic {@code SLVector}.
	 *
	 * @author Waffles
	 * @since May 28, 2026
	 * @version 1.1
	 *
	 * 
	 * @see SLVariable
	 * @see SLVector
	 */
	public static class Base extends SLVariable.Base implements SLVector
	{		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(int d, String l)
		{
			super(Type.FLOAT, d, l);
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
			super(Type.FLOAT, l, d);
		}
	}
	
	
	/**
	 * Completes the {@code SLVector} to four dimensions.
	 * 
	 * @param w  a w-coordinate
	 * @return  a cast declaration string
	 */
	public default String complete(float w)
	{		
		String vec = Label();
		for(int k = Dimension(); k < MAX_DIM; k++)
		{
			vec += ", " + (k < MAX_DIM - 1 ? "0.0" : w);
		}
		
		String dcl = SLData.declare(Type.FLOAT, 4);
		return dcl + "(" + vec + ")";
	}

	/**
	 * Indexes the {@code SLVector} with a color attribute.
	 * 
	 * @param idx  a vector index
	 * @return  an indexed string
	 */
	public default String col(int idx)
	{
		if(idx < 0)
			throw new ScriptError("An index < 0 was passed.");
		if(idx > 3)
			throw new ScriptError("An index > 3 was passed.");
		
		switch(idx)
		{
		case 0:
			return Label() + ".r";
		case 1:
			return Label() + ".g";
		case 2:
			return Label() + ".b";
		case 3:
			return Label() + ".a";
		default:
			return "";
		}
	}
	
	/**
	 * Indexes the {@code SLVector} with a space attribute.
	 * 
	 * @param idx  a vector index
	 * @return  an indexed string
	 */
	public default String get(int idx)
	{
		if(idx < 0)
			throw new ScriptError("An index < 0 was passed.");
		if(idx > 3)
			throw new ScriptError("An index > 3 was passed.");
		
		switch(idx)
		{
		case 0:
			return Label() + ".x";
		case 1:
			return Label() + ".y";
		case 2:
			return Label() + ".z";
		case 3:
			return Label() + ".w";
		default:
			return "";
		}
	}
}