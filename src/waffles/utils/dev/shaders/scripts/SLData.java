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
	 * Returns the {@code SLData} field.
	 * 
	 * @return  a data field
	 * 
	 * 
	 * @see GFXData
	 */
	public abstract GFXData Field();
	
		
	@Override
	public default String declare()
	{
		if(Dimension() < 1)
			throw new ScriptError("A graphics data type has dimension < 1.");
		if(Dimension() > 4)
			throw new ScriptError("A graphics data type has dimension > 4.");
		
		if(Dimension() == 1)
		{
			switch(Type())
			{
			case FLOAT:
			case MATRIX:
				return "float";
			case DOUBLE:
				return "double";
			case INTEGER:
				return "int";
			default:
				break;
			}
		}
		
		switch(Type())
		{
		case FLOAT:
			return "vec"  + Dimension();
		case MATRIX:
			return "mat"  + Dimension();
		case DOUBLE:
			return "dvec" + Dimension();	
		case INTEGER:
			return "ivec" + Dimension();
		case SAMPLER:
		{
			switch(Dimension())
			{
			case 1:
				return "sampler1D";
			case 2:
				return "sampler2D";
			case 3:
				return "samplerCube";
			default:
				break;
			}
		}
		default:
			return "";
		}
	}
	
	@Override
	public default int Dimension()
	{
		return Field().Dimension();
	}
	
	@Override
	public default int Count()
	{
		return Field().Count();
	}
}