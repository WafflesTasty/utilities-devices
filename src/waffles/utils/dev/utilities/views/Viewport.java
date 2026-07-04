package waffles.utils.dev.utilities.views;

import waffles.utils.alg.lin.measure.matrix.Matrices;
import waffles.utils.alg.lin.measure.matrix.Matrix;
import waffles.utils.alg.utilities.affine.Affine;
import waffles.utils.alg.utilities.affine.LinearMap;
import waffles.utils.alg.utilities.affine.Affine.Factory;
import waffles.utils.alg.utilities.matrix.LazyMatrix;
import waffles.utils.dev.utilities.views.crop.Croppable2D;
import waffles.utils.dev.utilities.views.frame.Frameable2D;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.convex.axial.cube.base.Rectangle;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spatial.bounds.Bounds2D;
import waffles.utils.geom.spatial.maps.GlobalMap;

/**
 * A {@code Viewport} defines a visible section of a {@code Window}.
 * Each {@code Viewport} provides a mapping between three coordinate systems.
 * <ul>
 * <li> The <b>frame space</b> is measured in unit coordinates, which are defined inside
 * the unit square of length 2. This space stretches across the entire {@link #Frame()}. </li>
 * <li> The <b>region space</b> is also measured in unit coordinates. This space stretches
 * the {@link #Region()} instead, which is a subsection of the frame space. </li>
 * <li> The <b>world space</b> defines its own coordinate system, and is
 * meant to represent the structure of the application.</li>
 * </ul>
 *
 * @author Waffles
 * @since Apr 15, 2026
 * @version 1.1
 *
 * 
 * @see Croppable2D
 * @see Frameable2D
 * @see LinearMap
 */
public class Viewport implements Croppable2D, Frameable2D, GlobalMap
{
	/**
	 * A {@code FrameToRegion} defines a {@code LazyMatrix} for a
	 * a {@code Viewport} which transforms objects from
	 * unit frame space to unit region space.
	 *
	 * @author Waffles
	 * @since Apr 17, 2026
	 * @version 1.1
	 *
	 * 
	 * @see LazyMatrix
	 */
	public class FrameToRegion extends LazyMatrix
	{
		@Override
		public Matrix compute(Integer dim)
		{
			Point o = Frame().Origin();
			Point p = Region().Origin();
			Arrow s = Region().Scale();
			Arrow r = Frame().Scale();
			
			
			Matrix m = Matrices.identity(dim);
			
			m.set(2 * (o.X() - p.X()) / s.X(), 0, dim - 1);
			m.set(2 * (o.Y() - p.Y()) / s.Y(), 1, dim - 1);
			
			m.set(r.X() / s.X(), 0, 0);
			m.set(r.Y() / s.Y(), 1, 1);
			
			return m;
		}
	}
	
	/**
	 * A {@code RegionToFrame} defines a {@code LazyMatrix} for a
	 * a {@code Viewport} which transforms objects from
	 * unit region space to unit frame space.
	 *
	 * @author Waffles
	 * @since Apr 17, 2026
	 * @version 1.1
	 *
	 * 
	 * @see LazyMatrix
	 */
	public class RegionToFrame extends LazyMatrix
	{
		@Override
		public Matrix compute(Integer dim)
		{
			Point o = Frame().Origin();
			Point p = Region().Origin();
			Arrow s = Region().Scale();
			Arrow r = Frame().Scale();
			
			
			Matrix m = Matrices.identity(dim);
			
			m.set(2 * (p.X() - o.X()) / r.X(), 0, dim - 1);
			m.set(2 * (p.Y() - o.Y()) / r.Y(), 1, dim - 1);
			
			m.set(s.X() / r.X(), 0, 0);
			m.set(s.Y() / r.Y(), 1, 1);
			
			return m;
		}
	}
	
	
	private Rectangle frame;
	private Rectangle region;
	
	private FrameToRegion utw;
	private RegionToFrame wtu;
	
	/**
	 * Creates a new {@code Viewport}.
	 * 
	 * @param f  a frame region
	 * 
	 * 
	 * @see Rectangle
	 */
	public Viewport(Rectangle f)
	{
		utw = new FrameToRegion();
		wtu = new RegionToFrame();
		frame = region = f;
	}
			
	/**
	 * Returns the frame of the {@code Viewport}.
	 * 
	 * @return  a view frame
	 * 
	 * 
	 * @see Rectangle
	 */
	public Rectangle Frame()
	{
		return frame;
	}
	
	
	/**
	 * Computes a map to the {@code Viewport} region.
	 * 
	 * @param a  an affine object
	 * @return   a mapped object
	 * 
	 * 
	 * @see Affine
	 */
	public Affine FrameToRegion(Affine a)
	{
		Factory f = a.Factory();
		Matrix s = f.Span();
		int r = s.Rows();
		
		Matrix m =  Matrix(r);
		Matrix n = m.times(s);
		return f.create(n);
	}
	
	/**
	 * Computes a map to the {@code Viewport} region.
	 * 
	 * @param a  an affine object
	 * @return   a mapped object
	 * 
	 * 
	 * @see Affine
	 */
	public Affine WorldToRegion(Affine a)
	{
		return a;
	}
	
	/**
	 * Computes a map to the {@code Viewport} frame.
	 * 
	 * @param a  an affine object
	 * @return   a mapped object
	 * 
	 * 
	 * @see Affine
	 */
	public Affine RegionToFrame(Affine a)
	{
		Factory f = a.Factory();
		Matrix s = f.Span();
		int r = s.Rows();
		
		Matrix m =  Inverse(r);
		Matrix n = m.times(s);
		return f.create(n);
	}
	
	/**
	 * Computes a map to the {@code Viewport} frame.
	 * 
	 * @param a  an affine object
	 * @return   a mapped object
	 * 
	 * 
	 * @see Affine
	 */
	public Affine RegionToWorld(Affine a)
	{
		return a;
	}
	
	
	@Override
	public void frameTo(HyperCuboid c)
	{
		frame = (Rectangle) c.Bounds().Box();
		setChanged();
	}
	
	@Override
	public void cropTo(HyperCuboid c)
	{
		region = (Rectangle) c.Bounds().Box();
		setChanged();
	}
	
	@Override
	public Affine unmap(Affine a)
	{
		return RegionToFrame(WorldToRegion(a));
	}
	
	@Override
	public Affine map(Affine a)
	{
		return RegionToWorld(FrameToRegion(a));
	}

		
	@Override
	public Rectangle Region()
	{
		return region;
	}
	
	@Override
	public Bounds2D Bounds()
	{
		return Frame().Bounds();
	}
	
	@Override
	public LazyMatrix UTW()
	{
		return utw;
	}
	
	@Override
	public LazyMatrix WTU()
	{
		return wtu;
	}
}
