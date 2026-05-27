package waffles.utils.dev.shaders.scripts;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.utilities.scripts.Declarative;
import waffles.utils.dev.utilities.scripts.ScriptError;
import waffles.utils.geom.utilities.Dimensional;
import waffles.utils.tools.patterns.properties.counters.Countable;
import waffles.utils.tools.patterns.properties.counters.Discernible;

/**
 * An {@code SLData} defines a scripting wrapper for a {@code GFXData}.
 *
 * @author Waffles
 * @since May 27, 2026
 * @version 1.1
 *
 * 
 * @see Declarative
 * @see Discernible
 * @see Dimensional
 * @see Countable
 */
public interface SLData extends Countable, Declarative, Discernible, Dimensional
{
	/**
	 * An {@code SLData.Type} defines a scripting data type.
	 *
	 * @author Waffles
	 * @since 13 May 2020
	 * @version 1.0
	 */
	public static enum Type
	{
		/**
		 * A 4-byte floating-point type.
		 */
		FLOAT,
		/**
		 * An 8-byte floating-point type.
		 */
		DOUBLE,
		/**
		 * A 32-bit integer type.
		 */
		INTEGER,
		/**
		 * A sampler type.
		 */
		SAMPLER,
		/**
		 * A matrix type.
		 */
		MATRIX;
	}
	
	
	/**
	 * Returns the {@code SLData} type.
	 * 
	 * @return  a data type
	 * 
	 * 
	 * @see Type
	 */
	public abstract Type Type();
	
	/**
	 * Returns the {@code SLData} source.
	 * 
	 * @return  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public abstract GFXData Data();
	
	
	@Override
	public default String declare()
	{
		if(Dimension() < 1)
			throw new ScriptError("A graphics data type has dimension < 1.");
		if(Dimension() > 4)
			throw new ScriptError("A graphics data type has dimension > 4.");
		
		String dcl = "";
		if(Dimension() == 1)
		{
			switch(Type())
			{
			case FLOAT:
			case MATRIX:
				dcl = "float"; break;
			case DOUBLE:
				dcl = "double"; break;
			case INTEGER:
				dcl = "int"; break;
			default:
				break;
			}
			
			if(Count() > 1)
			{
				dcl += "[" + Count() + "]";
			}
			
			return dcl;
		}
		
		switch(Type())
		{
		case FLOAT:
			dcl = "vec"  + Dimension(); break;
		case MATRIX:
			dcl = "mat"  + Dimension(); break;
		case DOUBLE:
			dcl = "dvec" + Dimension();	break;
		case INTEGER:
			dcl = "ivec" + Dimension(); break;
		case SAMPLER:
		{
			switch(Dimension())
			{
			case 1:
				dcl = "sampler1D"; break;
			case 2:
				dcl = "sampler2D"; break;
			case 3:
				dcl = "samplerCube"; break;
			default:
				break;
			}
		}
		default:
			break;
		}
		
		if(Count() > 1)
		{
			dcl += "[" + Count() + "]";
		}
		
		return dcl;
	}
	
	@Override
	public default int Dimension()
	{
		return Data().Dimension();
	}
	
	@Override
	public default int Count()
	{
		return Data().Count();
	}
}