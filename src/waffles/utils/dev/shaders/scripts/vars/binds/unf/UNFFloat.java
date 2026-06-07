package waffles.utils.dev.shaders.scripts.vars.binds.unf;

import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.vars.binds.Uniform;
import waffles.utils.dev.shaders.scripts.vars.data.SLFloat;
import waffles.utils.sys.memory.groups.GFXGlobal;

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
	 * @ßee GFXGlobal
	 */
	public UNFFloat(String l, GFXGlobal<?> s)
	{
		super(SLType.FLOAT, l, s);
	}
}