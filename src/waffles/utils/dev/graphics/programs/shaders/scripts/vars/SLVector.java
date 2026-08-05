package waffles.utils.dev.graphics.programs.shaders.scripts.vars;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.utilities.scripts.errors.ScriptError;
import waffles.utils.tools.primitives.Integers;

/**
 * An {@code SLVector} defines an {@code SLVariable} as a vector.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @param <N>  a number type
 * @see SLVariable
 */
public interface SLVector<N extends Number> extends SLVariable
{	
	/**
	 * Defines a maximum {@code SLVector} dimension.
	 */
	public static final int MAX_DIM = 4;

	
	/**
	 * Create a color index of the {@code SLVector}.
	 * 
	 * @param idx  an index set
	 * @return  a color index string
	 */
	public default String col(int... idx)
	{
		String vec = Label() + ".";
		for(int k = 0; k < idx.length; k++)
		{
			if(idx[k] < 0)
				throw new ScriptError("An index < 0 was passed.");
			if(idx[k] > 3)
				throw new ScriptError("An index > 3 was passed.");
			
			switch(idx[k])
			{
			case 0:
				vec += "r"; break;
			case 1:
				vec += "g"; break;
			case 2:
				vec += "b"; break;
			case 3:
				vec += "a"; break;
			default:
				 break;
			}
		}
		
		return vec;
	}
	
	/**
	 * Completes the vector to a new {@code SLVector}.
	 * 
	 * @param vals  a default vector
	 * @return   a completion string
	 */
	public default String complete(N... vals)
	{	
		String src = Label();
		if(Dimension() == MAX_DIM)
		{
			return src;
		}
		
		int max = Integers.min(vals.length, MAX_DIM);
		for(int k = Dimension(); k < max; k++)
		{
			src += ", " + vals[k];
		}
		
		String dcl = SLType.declare(Type(), max);
		return dcl + "(" + src + ")";
	}
		
	/**
	 * Create a space index of the {@code SLVector}.
	 * 
	 * @param idx  an index set
	 * @return  a space index string
	 */
	public default String get(int... idx)
	{
		String vec = Label() + ".";
		for(int k = 0; k < idx.length; k++)
		{
			if(idx[k] < 0)
				throw new ScriptError("An index < 0 was passed.");
			if(idx[k] > 3)
				throw new ScriptError("An index > 3 was passed.");
			
			switch(idx[k])
			{
			case 0:
				vec += "x"; break;
			case 1:
				vec += "y"; break;
			case 2:
				vec += "z"; break;
			case 3:
				vec += "w"; break;
			default:
				 break;
			}
		}
		
		return vec;
	}

	
	@Override
	public default String cast(int dim)
	{		
		int d = Dimension();
		if(dim == d)
			return Label();
		if(dim  < d)
		{
			int[] idx = new int[dim];
			for(int k = 0; k < dim; k++)
			{
				idx[k] = k;
			}
			
			return get(idx);
		}
		
		
		String cast = "";
		cast += SLType.declare(Type(), dim);
		cast += "(" + Label();
		for(int k = d; k < dim; k++)
		{
			if(k == d)
			{
				cast += ", ";
			}
			
			cast += "0";
		}
		
		cast += ")";
		return cast;
	}
}