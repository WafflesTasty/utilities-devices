package waffles.utils.dev.graphics.programs.shaders.scripts;

import waffles.utils.dev.graphics.programs.groups.GFXData;
import waffles.utils.dev.utilities.scripts.Declarative;
import waffles.utils.geom.utilities.Dimensional;
import waffles.utils.tools.patterns.properties.Countable;

/**
 * An {@code SLData} defines a scripting wrapper for a {@code GFXData}.
 *
 * @author Waffles
 * @since May 27, 2026
 * @version 1.1
 *
 * 
 * @see Declarative
 * @see Dimensional
 * @see Countable
 */
public interface SLData extends Countable, Declarative, Dimensional
{
	/**
	 * Returns the {@code SLData} type.
	 * 
	 * @return  a data type
	 * 
	 * 
	 * @see SLType
	 */
	public abstract SLType Type();
	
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
		return SLType.declare(Type(), Dimension());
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
}