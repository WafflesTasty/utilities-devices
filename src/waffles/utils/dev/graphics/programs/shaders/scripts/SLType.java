package waffles.utils.dev.graphics.programs.shaders.scripts;

import waffles.utils.dev.graphics.programs.groups.GFXData;
import waffles.utils.dev.graphics.programs.groups.GFXType;
import waffles.utils.dev.utilities.scripts.errors.ScriptError;

/**
 * An {@code SLType} defines a primitive scripting data type.
 *
 * @author Waffles
 * @since 13 May 2020
 * @version 1.0
 */
public enum SLType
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
	
	
	/**
	 * Constructs a declaration string for an {@code SLType}.
	 * 
	 * @param type  a data type
	 * @param dim   a data dimension
	 * @return  a declaration string
	 */
	public static String declare(SLType type, int dim)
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
	 * Converts an {@code SLType} to a {@code GFXType}.
	 * 
	 * @param t  a scripting data type
	 * @return   a graphics data type
	 * 
	 * 
	 * @see GFXData
	 */
	public static GFXType convert(SLType t)
	{
		switch(t)
		{
		case INTEGER:
		case SAMPLER:
			return GFXType.INTEGER;
		case DOUBLE:
			return GFXType.DOUBLE;			
		case FLOAT:
		case MATRIX:
			return GFXType.FLOAT;
		default:
			return null;
		}
	}
}