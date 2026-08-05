package waffles.utils.dev.graphics.programs.shaders.scripts.vars;

import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.utilities.scripts.Definitive;
import waffles.utils.tools.patterns.properties.Discernible;

/**
 * An {@code SLBinding} defines an {@code SLVariable} that is
 * bound to a labelled variable of a {@code Shader}.
 *
 * @author Waffles
 * @since May 27, 2026
 * @version 1.1
 *
 * 
 * @see Discernible
 * @see Definitive
 * @see SLVariable
 */
public interface SLBinding extends SLVariable, Definitive, Discernible
{
	/**
	 * Constructs a header for the {@code SLBinding}.
	 * 
	 * @return  a data header
	 */
	public default String Header()
	{
		String head = "location";
		if(Type() == SLType.SAMPLER)
		{
			head = "binding";
		}
		
		return "layout(" + head + " = " + ID() + ")";
	}
	

	@Override
	public default String define(Stage s)
	{
		String def = "\r\n";
		def +=  Header() +  "\r\n";
		def += declare() + ";\r\n";
		return def;
	}
}