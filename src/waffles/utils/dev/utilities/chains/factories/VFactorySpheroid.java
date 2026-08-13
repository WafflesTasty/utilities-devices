package waffles.utils.dev.utilities.chains.factories;

import waffles.utils.dev.gfx.programs.shaders.GeometryShader.Mode;
import waffles.utils.dev.utilities.chains.VChain;
import waffles.utils.dev.utilities.chains.VFactory;
import waffles.utils.dev.utilities.chains.shapes.VChainSpheroid2D;
import waffles.utils.dev.utilities.chains.shapes.spheroid.LineIndex;
import waffles.utils.dev.utilities.chains.shapes.spheroid.TriangleIndex;
import waffles.utils.geom.shapes.convex.axial.sphere.HyperSpheroid;
import waffles.utils.geom.shapes.convex.axial.sphere.HyperSpheroid2D;
import waffles.utils.tools.collections.iterators.counters.ModCounter;

/**
 * A {@code VFactoryCuboid} generates a {@code VChain} for a {@code HyperCuboid}.
 *
 * @author Waffles
 * @since 21 Feb 2026
 * @version 1.1
 *
 * 
 * @see VFactory
 */
public class VFactorySpheroid implements VFactory
{
	/**
	 * Defines a default vertex count.
	 */
	public static int DEF_COUNT = 32;
	
	
	private int count;
	private Mode mode;
	
	private HyperSpheroid sphere;
	
	/**
	 * Creates a new {@code VFactorySpheroid}.
	 * 
	 * @param s  a spheroid
	 * @param m  a vertex mode
	 * 
	 * 
	 * @see HyperSpheroid
	 */
	public VFactorySpheroid(HyperSpheroid s, Mode m)
	{
		this(s, m, DEF_COUNT);
	}
	
	/**
	 * Creates a new {@code VFactorySpheroid}.
	 * 
	 * @param s  a spheroid
	 * @param m  a vertex mode
	 * @param c  a vertex count
	 * 
	 * 
	 * @see HyperSpheroid
	 */
	public VFactorySpheroid(HyperSpheroid s, Mode m, int c)
	{
		sphere = s;
		count = c;
		mode = m;
	}
	
		
	@Override
	public HyperSpheroid Geometry()
	{
		return sphere;
	}
	
	@Override
	public VChain Chain()
	{
		int dim = Dimension();
		if(dim == 2)
		{
			HyperSpheroid2D s = (HyperSpheroid2D) sphere;
			switch(mode)
			{
			case LINES:
				return new VChainSpheroid2D(s, count + 0, () -> new LineIndex( 0, count - 1, count, 2));
			case LINES_ADJ:
				return new VChainSpheroid2D(s, count + 0, () -> new LineIndex(-1, count - 1, count, 4));
			case LINE_LOOP:
				return new VChainSpheroid2D(s, count + 0, () -> new ModCounter(count,  0, count - 1));
			case LINE_STRIP:
				return new VChainSpheroid2D(s, count + 0, () -> new ModCounter(count,  0, count));
			case LINE_STRIP_ADJ:
				return new VChainSpheroid2D(s, count + 0, () -> new ModCounter(count, -1, count + 1));
			case TRIANGLES:
				return new VChainSpheroid2D(s, count + 1, () -> new TriangleIndex(0, count - 1, count, 3));
			case TRIANGLE_FAN:
				return new VChainSpheroid2D(s, count + 1, () -> new ModCounter(-1, count - 1, count + 1));
			case TRIANGLE_STRIP:
				return new VChainSpheroid2D(s, count + 1, () -> new TriangleIndex(0, count - 1, count, 2));
			case POINTS:
				return new VChainSpheroid2D(s, count);
			default:
				return null;
			}
		}
		
		if(dim == 3)
		{
			return new VFactoryOrthoplex(sphere, mode).Chain();
		}

		return null;
	}
	
	@Override
	public Mode Mode()
	{
		return mode;
	}
}