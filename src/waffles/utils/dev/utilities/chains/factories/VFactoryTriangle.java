package waffles.utils.dev.utilities.chains.factories;

import waffles.utils.dev.gfx.programs.shaders.GeometryShader.Mode;
import waffles.utils.dev.utilities.chains.VChain;
import waffles.utils.dev.utilities.chains.VFactory;
import waffles.utils.dev.utilities.chains.shapes.VChainHull;
import waffles.utils.geom.shapes.convex.hulls.triangle.Triangle;

/**
 * A {@code VFactoryTriangle} generates a {@code VChain} for a {@code Triangle}.
 *
 * @author Waffles
 * @since 21 Feb 2026
 * @version 1.1
 *
 * 
 * @see VFactory
 */
public class VFactoryTriangle implements VFactory
{
	private static Integer[] LINES 		= new Integer[]
	{
		0, 1,  1, 2,  2, 0
	};
	private static Integer[] LINES_ADJ 	= new Integer[]
	{
		2, 0, 1, 2,  0, 1, 2, 0,  1, 2, 0, 1
	};
	private static Integer[] TRIANGLES 	= new Integer[]
	{
		0, 1, 2
	};


	private Mode mode;
	private Triangle tri;
	
	/**
	 * Creates a new {@code VFactoryTriangle}.
	 * 
	 * @param t  a source triangle
	 * @param m  a vertex mode
	 * 
	 * 
	 * @see Triangle
	 */
	public VFactoryTriangle(Triangle t, Mode m)
	{
		mode = m;
		tri = t;
	}
	
		
	@Override
	public Triangle Geometry()
	{
		return tri;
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
				return new VChainHull(tri, LINES);
			case LINES_ADJ:
			case LINE_STRIP_ADJ:
				return new VChainHull(tri, LINES_ADJ);
			case TRIANGLES:
			case TRIANGLE_FAN:
			case TRIANGLE_STRIP:
				return new VChainHull(tri, TRIANGLES);
			case POINTS:
				return new VChainHull(tri);
			default:
				return null;
			}
		}
		
		if(dim == 3)
		{
			switch(mode)
			{
			case LINES:
				return new VChainHull(tri, LINES);
			case TRIANGLES:
			case TRIANGLE_STRIP:
				return new VChainHull(tri, TRIANGLES);
			case POINTS:
				return new VChainHull(tri);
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