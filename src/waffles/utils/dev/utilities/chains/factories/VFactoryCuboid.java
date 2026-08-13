package waffles.utils.dev.utilities.chains.factories;

import waffles.utils.dev.gfx.programs.shaders.GeometryShader.Mode;
import waffles.utils.dev.utilities.chains.VChain;
import waffles.utils.dev.utilities.chains.VFactory;
import waffles.utils.dev.utilities.chains.shapes.VChainHull;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;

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
public class VFactoryCuboid implements VFactory
{
	private static Integer[] LINES_2D 			= new Integer[]
	{
		0, 2, 2, 3,  3, 1, 1, 0
	};
	private static Integer[] LINES_ADJ_2D 		= new Integer[]
	{
		1, 0, 2, 3,  0, 2, 3, 1,
		2, 3, 1, 0,  3, 1, 0, 2
	};
	private static Integer[] LINE_LOOP_2D 		= new Integer[]
	{
		0, 2, 3, 1
	};
	private static Integer[] LINE_STRIP_2D 		= new Integer[]
	{
		0, 2, 3, 1, 0
	};
	private static Integer[] LINE_STRIP_ADJ_2D 	= new Integer[]
	{
		1, 0, 2, 3, 1, 0, 2
	};

	private static Integer[] TRIANGLES_2D 		= new Integer[]
	{
		0, 2, 3, 0, 1, 3
	};
	private static Integer[] TRIANGLE_FAN_2D 	= new Integer[]
	{
		0, 1, 3, 2
	};
	private static Integer[] TRIANGLE_STRIP_2D 	= new Integer[]
	{
		0, 2, 1, 3
	};
	
	private static Integer[] LINES_3D 			= new Integer[]
	{
		2, 0, 0, 1,  1, 3, 3, 2,
		3, 1, 1, 5,  5, 7, 7, 3,
		1, 0, 0, 4,  4, 5, 5, 1,
		5, 4, 4, 6,  6, 7, 7, 5,
		4, 0, 0, 2,  2, 6, 6, 4,
		6, 2, 2, 3,  3, 7, 7, 6
	};
	private static Integer[] TRIANGLES_3D 		= new Integer[]
	{
		2, 0, 3,  0, 1, 3,
		3, 1, 7,  1, 5, 7,
		5, 4, 7,  4, 6, 7,
		6, 2, 7,  2, 3, 7,
		1, 0, 5,  0, 4, 5,
		4, 0, 6,  0, 2, 6
	};
	private static Integer[] TRIANGLE_STRIP_3D 	= new Integer[]
	{
		2, 0, 3, 1, 7, 5,
		1, 0, 5, 4, 7, 6,
		4, 0, 6, 2, 7, 3
	};

	
	private Mode mode;
	private HyperCuboid cube;
	
	/**
	 * Creates a new {@code VFactoryCuboid}.
	 * 
	 * @param c  a source cuboid
	 * @param m  a vertex mode
	 * 
	 * 
	 * @see HyperCuboid
	 */
	public VFactoryCuboid(HyperCuboid c, Mode m)
	{
		cube = c;
		mode = m;
	}
	
		
	@Override
	public HyperCuboid Geometry()
	{
		return cube;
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
				return new VChainHull(cube, LINES_2D);
			case LINES_ADJ:
				return new VChainHull(cube, LINES_ADJ_2D);
			case LINE_LOOP:
				return new VChainHull(cube, LINE_LOOP_2D);
			case LINE_STRIP:
				return new VChainHull(cube, LINE_STRIP_2D);
			case LINE_STRIP_ADJ:
				return new VChainHull(cube, LINE_STRIP_ADJ_2D);
			case TRIANGLES:
				return new VChainHull(cube, TRIANGLES_2D);
			case TRIANGLE_FAN:
				return new VChainHull(cube, TRIANGLE_FAN_2D);
			case TRIANGLE_STRIP:
				return new VChainHull(cube, TRIANGLE_STRIP_2D);
			case POINTS:
				return new VChainHull(cube);
			default:
				return null;
			}
		}
		
		if(dim == 3)
		{
			switch(mode)
			{
			case LINES:
				return new VChainHull(cube, LINES_3D);
			case TRIANGLES:
				return new VChainHull(cube, TRIANGLES_3D);
			case TRIANGLE_STRIP:
				return new VChainHull(cube, TRIANGLE_STRIP_3D);
			case POINTS:
				return new VChainHull(cube);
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