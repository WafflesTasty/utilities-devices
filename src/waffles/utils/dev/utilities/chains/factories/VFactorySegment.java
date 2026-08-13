package waffles.utils.dev.utilities.chains.factories;

import waffles.utils.dev.gfx.programs.shaders.GeometryShader.Mode;
import waffles.utils.dev.utilities.chains.VChain;
import waffles.utils.dev.utilities.chains.VFactory;
import waffles.utils.dev.utilities.chains.shapes.VChainHull;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.convex.hulls.line.Segment;

/**
 * A {@code VFactorySegment} generates a {@code VChain} for a {@code Segment}.
 *
 * @author Waffles
 * @since 21 Feb 2026
 * @version 1.1
 *
 * 
 * @see VFactory
 */
public class VFactorySegment implements VFactory
{
	private static Integer[] LINES 		= new Integer[]
	{
		0, 1
	};
	private static Integer[] LINES_ADJ 	= new Integer[]
	{
		1, 0, 1, 0
	};
	private static Integer[] TRIANGLES 	= new Integer[]
	{
		0, 1, 0
	};


	private Mode mode;
	private Segment seg;
	
	/**
	 * Creates a new {@code VFactoryCuboid}.
	 * 
	 * @param s  a source segment
	 * @param m  a vertex mode
	 * 
	 * 
	 * @see HyperCuboid
	 */
	public VFactorySegment(Segment s, Mode m)
	{
		mode = m;
		seg = s;
	}
	
		
	@Override
	public Segment Geometry()
	{
		return seg;
	}
	
	@Override
	public VChain Chain()
	{
		int dim = Dimension();
		if(dim == 2)
		{
			switch(mode)
			{
			case LINES:
			case LINE_LOOP:
			case LINE_STRIP:
				return new VChainHull(seg, LINES);
			case LINES_ADJ:
			case LINE_STRIP_ADJ:
				return new VChainHull(seg, LINES_ADJ);
			case TRIANGLES:
			case TRIANGLE_FAN:
			case TRIANGLE_STRIP:
				return new VChainHull(seg, TRIANGLES);
			case POINTS:
				return new VChainHull(seg);
			default:
				return null;
			}
		}
		
		if(dim == 3)
		{
			switch(mode)
			{
			case LINES:
				return new VChainHull(seg, LINES);
			case TRIANGLES:
			case TRIANGLE_STRIP:
				return new VChainHull(seg, TRIANGLES);
			case POINTS:
				return new VChainHull(seg);
			default:
				return null;
			}
		}
		
		return null;
	}
	
	@Override
	public Mode Mode()
	{
		return mode;
	}
}