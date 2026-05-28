package waffles.utils.dev.shaders.scripts;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.utilities.scripts.Declarative;
import waffles.utils.dev.utilities.scripts.ScriptError;
import waffles.utils.geom.utilities.Dimensional;
import waffles.utils.lang.utilities.patterns.Labelled;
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
 * @see Labelled
 */
public interface SLData extends Countable, Declarative, Discernible, Dimensional
{
	/**
	 * Constructs a declaration string for an {@code SLData}.
	 * 
	 * @param type  a data type
	 * @param dim   a data dimension
	 * @return  a declaration string
	 */
	public static String declare(Type type, int dim)
	{
		if(dim < 1)
			throw new ScriptError("A graphics data type has dimension < 1.");
		if(dim > 4)
			throw new ScriptError("A graphics data type has dimension > 4.");
		
		if(dim == 1)
		{
			switch(type)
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
		
		switch(type)
		{
		case FLOAT:
			return "vec"  + dim;
		case MATRIX:
			return "mat"  + dim;
		case DOUBLE:
			return "dvec" + dim;	
		case INTEGER:
			return "ivec" + dim;
		case SAMPLER:
		{
			switch(dim)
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
	
	/**
	 * Converts a {@code SLData} type to a {@code GFXData} type.
	 * 
	 * @param t  a scripting data type
	 * @return   a graphics data type
	 * 
	 * 
	 * @see GFXData
	 */
	public static GFXData.Type convert(Type t)
	{
		switch(t)
		{
		case INTEGER:
			return GFXData.Type.INTEGER;
		case DOUBLE:
			return GFXData.Type.DOUBLE;			
		case FLOAT:
		case MATRIX:
			return GFXData.Type.FLOAT;
		case SAMPLER:
			return GFXData.Type.ASSET;
		default:
			return null;
		}
	}
	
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
	
	/**
	 * Constructs a data type string.
	 * 
	 * @return  a type string
	 */
	public default String DataType()
	{
		return declare(Type(), Dimension());
	}
	
		
	@Override
	public default String declare()
	{
		return DataType();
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
	
	@Override
	public default int ID()
	{
		return Field().ID();
	}
}