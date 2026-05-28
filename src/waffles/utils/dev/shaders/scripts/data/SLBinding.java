package waffles.utils.dev.shaders.scripts.data;

import waffles.utils.dev.utilities.scripts.Definitive;
import waffles.utils.sys.memory.shaders.GFXShader.Stage;
import waffles.utils.tools.patterns.properties.counters.Indexable;

/**
 * An {@code SLBinding} defines {@code SLData} that is bound to
 * an input or output variable of a {@code Shader}.
 *
 * @author Waffles
 * @since May 27, 2026
 * @version 1.1
 *
 * 
 * @see SLVariable
 * @see Definitive
 * @see Indexable
 */
public interface SLBinding extends SLVariable, Definitive, Indexable
{
	/**
	 * Constructs a header for the {@code SLBinding}.
	 * 
	 * @return  a data header
	 */
	public default String Header()
	{
		if(Type() == Type.SAMPLER)
		{
			return "layout(binding = " + ID() + ")";
		}
		
		return "layout(location = " + Index() + ")";
	}
	

	@Override
	public default String define(Stage s)
	{
		String def = Header() + "\r\n";
		def += declare() + ";\r\n";
		return def;
	}
}