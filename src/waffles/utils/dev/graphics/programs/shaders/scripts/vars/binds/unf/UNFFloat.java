package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Uniform;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLFloat;

/**
 * A {@code UNFFloat} defines a floating-point {@code Uniform}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLFloat
 * @see Uniform
 */
public class UNFFloat extends Uniform implements SLFloat
{
	/**
	 * Creates a new {@code UNFFloat}.
	 * 
	 * @param l  a data label
	 * @param s  a data source
	 * 
	 * 
	 * @ßee GFXField
	 */
	public UNFFloat(String l, GFXField<?> s)
	{
		super(SLType.FLOAT, l, s);
	}
}