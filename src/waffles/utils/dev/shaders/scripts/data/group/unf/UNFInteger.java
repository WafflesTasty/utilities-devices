package waffles.utils.dev.shaders.scripts.data.group.unf;

import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.data.group.Uniform;
import waffles.utils.dev.shaders.scripts.vars.data.SLInteger;
import waffles.utils.sys.memory.groups.GFXGlobal;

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
	 * @ßee GFXGlobal
	 */
	public UNFInteger(String l, GFXGlobal<?> s)
	{
		super(SLType.INTEGER, l, s);
	}
}