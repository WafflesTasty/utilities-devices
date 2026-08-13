package waffles.utils.dev.utilities.chains;

import waffles.utils.dev.gfx.programs.shaders.GeometryShader.Mode;
import waffles.utils.geom.shapes.Geometry;
import waffles.utils.geom.utilities.Dimensional;

/**
 * A {@code VFactory} generates a {@code VChain} from a {@code Geometry}.
 *
 * @author Waffles
 * @since 21 Feb 2026
 * @version 1.1
 * 
 * 
 * @see Dimensional
 */
public interface VFactory extends Dimensional
{
	/**
	 * Returns the mode of the {@code VFactory}.
	 * 
	 * @return  a chain mode
	 */
	public abstract Mode Mode();
	
	/**
	 * Returns the geometry of the {@code VFactory}.
	 * 
	 * @return  a geometry
	 * 
	 * 
	 * @see Geometry
	 */
	public abstract Geometry Geometry();
	
	/**
	 * Returns the chain of the {@code VFactory}.
	 * 
	 * @return  a vertex chain
	 * 
	 * 
	 * @see VChain
	 */
	public default VChain Chain()
	{
		return VChains.of(Geometry(), Mode());
	}

	
	@Override
	public default int Dimension()
	{
		return Geometry().Dimension();
	}
}