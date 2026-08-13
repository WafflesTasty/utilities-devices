package waffles.utils.dev.utilities.chains;

import waffles.utils.dev.gfx.programs.shaders.GeometryShader.Mode;
import waffles.utils.dev.utilities.chains.factories.VFactoryCuboid;
import waffles.utils.dev.utilities.chains.factories.VFactorySegment;
import waffles.utils.dev.utilities.chains.factories.VFactorySpheroid;
import waffles.utils.dev.utilities.chains.factories.VFactoryTriangle;
import waffles.utils.geom.shapes.Geometry;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.convex.axial.sphere.HyperSpheroid;
import waffles.utils.geom.shapes.convex.hulls.line.Segment;
import waffles.utils.geom.shapes.convex.hulls.triangle.Triangle;

/**
 * The {@code VChains} class defines methods to generate vertex chains from {@code Geometry}.
 *
 * @author Waffles
 * @since 24 Feb 2026
 * @version 1.1
 */
public class VChains
{
	/**
	 * Chooses an optimal vertex chain for a {@code Geometry}.
	 *
	 * @param g  a geometric shape
	 * @param m  a vertex chain mode
	 * @return   a vertex chain
	 *
	 *
	 * @see Geometry
	 * @see VChain
	 * @see Mode
	 */
	public static VChain of(Geometry g, Mode m)
	{
		if(g instanceof Segment)
			return of((Segment) g, m);
		if(g instanceof Triangle)
			return of((Triangle) g, m);		
		if(g instanceof HyperCuboid)
			return of((HyperCuboid) g, m);
		if(g instanceof HyperSpheroid)
			return of((HyperSpheroid) g, m);
		
		return null;
	}

	
	/**
	 * Generates a {@code VChain} from a {@code HyperCuboid}.
	 * 
	 * @param c  a cuboid shape
	 * @param m  a vertex mode
	 * @return   a vertex chain
	 * 
	 * 
	 * @see HyperCuboid
	 * @see VChain
	 */
	public static VChain of(HyperCuboid c, Mode m)
	{
		return new VFactoryCuboid(c, m).Chain();
	}
		
	/**
	 * Generates a {@code VChain} from a {@code HyperSpheroid}.
	 * 
	 * @param s  a spheroid shape
	 * @param m  a vertex mode
	 * @param c  a vertex count
	 * @return   a vertex chain
	 * 
	 * 
	 * @see HyperSpheroid
	 * @see VChain
	 */
	public static VChain of(HyperSpheroid s, Mode m, int c)
	{
		return new VFactorySpheroid(s, m, c).Chain();
	}

	/**
	 * Generates a {@code VChain} from a {@code HyperSpheroid}.
	 * 
	 * @param s  a spheroid shape
	 * @param m  a vertex mode
	 * @return   a vertex chain
	 * 
	 * 
	 * @see HyperSpheroid
	 * @see VChain
	 */
	public static VChain of(HyperSpheroid s, Mode m)
	{
		return of(s, m, VFactorySpheroid.DEF_COUNT);
	}

	
	/**
	 * Generates a {@code VChain} from a {@code Triangle}.
	 * 
	 * @param t  a triangle
	 * @param m  a vertex mode
	 * @return   a vertex chain
	 * 
	 * 
	 * @see Triangle
	 * @see VChain
	 */
	public static VChain of(Triangle t, Mode m)
	{
		return new VFactoryTriangle(t, m).Chain();
	}
	
	/**
	 * Generates a {@code VChain} from a {@code Segment}.
	 * 
	 * @param s  a segment
	 * @param m  a vertex mode
	 * @return   a vertex chain
	 * 
	 * 
	 * @see Segment
	 * @see VChain
	 */
	public static VChain of(Segment s, Mode m)
	{
		return new VFactorySegment(s, m).Chain();
	}


	private VChains()
	{
		// NOT APPLICABLE
	}
}