package waffles.utils.dev.utilities.chains.factories;

import waffles.utils.dev.gfx.programs.shaders.GeometryShader.Mode;
import waffles.utils.dev.utilities.chains.VChain;
import waffles.utils.dev.utilities.chains.VFactory;
import waffles.utils.dev.utilities.chains.shapes.VChainOrthoplex;
import waffles.utils.geom.shapes.convex.axial.sphere.HyperSphere;
import waffles.utils.geom.shapes.convex.axial.sphere.HyperSpheroid;

/**
 * A {@code VFactoryOrthoplex} generates a {@code VChain} for an {@code Orthoplex}.
 *
 * @author Waffles
 * @since 21 Feb 2026
 * @version 1.1
 *
 * 
 * @see VFactory
 */
public class VFactoryOrthoplex implements VFactory
{
	private static Integer[] LINES_2D 			= new Integer[]
	{
		0, 2,  2, 1,  1, 3,  3, 0
	};
	private static Integer[] LINES_ADJ_2D 		= new Integer[]
	{
		3, 0, 2, 1,  0, 2, 1, 3,
		2, 1, 3, 0,  1, 3, 0, 2
	};
	private static Integer[] LINE_LOOP_2D 		= new Integer[]
	{
		0, 2, 1, 3
	};
	private static Integer[] LINE_STRIP_2D 		= new Integer[]
	{
		0, 2, 1, 3, 0
	};
	private static Integer[] LINE_STRIP_ADJ_2D 	= new Integer[]
	{
		3, 0, 2, 1, 3, 0, 1
	};

	private static Integer[] TRIANGLES_2D 		= new Integer[]
	{
		0, 2, 3,  0, 1, 3
	};
	private static Integer[] TRIANGLE_FAN_2D 	= new Integer[]
	{
		0, 2, 1, 3
	};
	private static Integer[] TRIANGLE_STRIP_2D 	= new Integer[]
	{
		0, 2, 3, 1
	};
	
	private static Integer[] LINES_3D 			= new Integer[]
	{
		0, 2,  2, 1,  1, 3,  3, 0,
		0, 4,  4, 1,  1, 5,  5, 2,
		2, 4,  4, 3,  3, 5,  5, 0
	};
	private static Integer[] LINE_LOOP_3D 		= new Integer[]
	{
		0, 2, 1, 3,  0, 4, 1, 5,  2, 4, 3, 5
	};	
	private static Integer[] TRIANGLES_3D 		= new Integer[]
	{
		0, 2, 4,  4, 2, 1,  1, 2, 5,  5, 2, 0,
		0, 3, 5,  5, 3, 1,  1, 3, 4,  4, 3, 0
	};

	
	private Mode mode;
	private HyperSpheroid sphere;
	
	/**
	 * Creates a new {@code VFactoryCuboid}.
	 * 
	 * @param s  a source spheroid
	 * @param m  a vertex mode
	 * 
	 * 
	 * @see HyperSphere
	 */
	public VFactoryOrthoplex(HyperSpheroid s, Mode m)
	{
		sphere = s;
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
			switch(mode)
			{
			case LINES:
				return new VChainOrthoplex(sphere, LINES_2D);
			case LINES_ADJ:
				return new VChainOrthoplex(sphere, LINES_ADJ_2D);
			case LINE_LOOP:
				return new VChainOrthoplex(sphere, LINE_LOOP_2D);
			case LINE_STRIP:
				return new VChainOrthoplex(sphere, LINE_STRIP_2D);
			case LINE_STRIP_ADJ:
				return new VChainOrthoplex(sphere, LINE_STRIP_ADJ_2D);
			case TRIANGLES:
				return new VChainOrthoplex(sphere, TRIANGLES_2D);
			case TRIANGLE_FAN:
				return new VChainOrthoplex(sphere, TRIANGLE_FAN_2D);
			case TRIANGLE_STRIP:
				return new VChainOrthoplex(sphere, TRIANGLE_STRIP_2D);
			case POINTS:
				return new VChainOrthoplex(sphere);
			default:
				return null;
			}
		}
		
		if(dim == 3)
		{
			switch(mode)
			{
			case LINES:
				return new VChainOrthoplex(sphere, LINES_3D);
			case LINE_LOOP:
				return new VChainOrthoplex(sphere, LINE_LOOP_3D);				
			case TRIANGLES:
				return new VChainOrthoplex(sphere, TRIANGLES_3D);
			case POINTS:
				return new VChainOrthoplex(sphere);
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