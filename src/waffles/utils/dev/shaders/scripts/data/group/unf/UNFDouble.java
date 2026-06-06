package waffles.utils.dev.shaders.scripts.data.group.unf;

import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.data.group.Uniform;
import waffles.utils.dev.shaders.scripts.vars.data.SLDouble;
import waffles.utils.sys.memory.groups.GFXGlobal;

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
	 * @ßee GFXGlobal
	 */
	public UNFDouble(String l, GFXGlobal<?> s)
	{
		super(SLType.DOUBLE, l, s);
	}
}