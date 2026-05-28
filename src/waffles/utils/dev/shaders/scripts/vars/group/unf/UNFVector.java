package waffles.utils.dev.shaders.scripts.vars.group.unf;

import waffles.utils.dev.shaders.scripts.vars.SLVector;
import waffles.utils.dev.shaders.scripts.vars.group.Uniform;
import waffles.utils.sys.memory.groups.GFXGlobal;

/**
 * A {@code UNFVector} defines a {@code Uniform} for vectors.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLVector
 * @see Uniform
 */
public class UNFVector extends Uniform implements SLVector
{
	/**
	 * Creates a new {@code UNFVector}.
	 * 
	 * @param l  a data label
	 * @param s  a data source
	 * 
	 * 
	 * @ßee GFXGlobal
	 */
	public UNFVector(String l, GFXGlobal<?> s)
	{
		super(Type.FLOAT, l, s);
	}


	@Override
	public String DataType()
	{
		int dim = Dimension();
		if(dim > 1)
		{
			return "vec" + dim;
		}
		
		return "float";
	}
}