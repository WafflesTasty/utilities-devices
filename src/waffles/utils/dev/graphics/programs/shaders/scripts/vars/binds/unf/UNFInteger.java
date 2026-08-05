package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Uniform;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLInteger;

/**
 * A {@code UNFInteger} defines an integer {@code Uniform}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLInteger
 * @see Uniform
 */
public class UNFInteger extends Uniform implements SLInteger
{
	/**
	 * Creates a new {@code UNFInteger}.
	 * 
	 * @param l  a data label
	 * @param s  a data source
	 * 
	 * 
	 * @ßee GFXField
	 */
	public UNFInteger(String l, GFXField<?> s)
	{
		super(SLType.INTEGER, l, s);
	}
}