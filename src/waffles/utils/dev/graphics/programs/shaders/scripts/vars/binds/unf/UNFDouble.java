package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Uniform;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLDouble;

/**
 * A {@code UNFDouble} defines a double-precision {@code Uniform}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLDouble
 * @see Uniform
 */
public class UNFDouble extends Uniform implements SLDouble
{
	/**
	 * Creates a new {@code UNFDouble}.
	 * 
	 * @param l  a data label
	 * @param s  a data source
	 * 
	 * 
	 * @ßee GFXField
	 */
	public UNFDouble(String l, GFXField<?> s)
	{
		super(SLType.DOUBLE, l, s);
	}
}