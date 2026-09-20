package waffles.utils.dev.utilities.views;

import waffles.utils.alg.lin.measure.matrix.Matrices;
import waffles.utils.alg.lin.measure.matrix.Matrix;
import waffles.utils.alg.lin.measure.matrix.fixed.Matrix4x4;
import waffles.utils.alg.lin.measure.matrix.types.orthogonal.Identity;
import waffles.utils.alg.utilities.affine.Affine;
import waffles.utils.alg.utilities.affine.LinearMap;
import waffles.utils.alg.utilities.affine.Affine.Factory;
import waffles.utils.dev.utilities.views.crop.Croppable2D;
import waffles.utils.dev.utilities.views.frame.Frameable2D;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.convex.axial.cube.base.Rectangle;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;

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
public class Viewport implements Croppable2D, Frameable2D, LinearMap
{
	private Rectangle frame;
	private Rectangle region;
	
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
		frame = region = f;
	}

	/**
	 * Returns a screen-to-world {@code Matrix}.
	 * 
	 * @return  a global matrix
	 * 
	 * 
	 * @see Matrix4x4
	 */
	public Matrix4x4 ScreenToWorld()
	{
		return (Matrix4x4) Matrix(4);
	}
	
	/**
	 * Returns a world-to-screen {@code Matrix}.
	 * 
	 * @return  a global matrix
	 * 
	 * 
	 * @see Matrix4x4
	 */
	public Matrix4x4 WorldToScreen()
	{
		return (Matrix4x4) Inverse(4);
	}
	
	/**
	 * Maps an {@code Affine} from frame to region.
	 * 
	 * @param a  an affine object
	 * @return   a mapped object
	 * 
	 * 
	 * @see Affine
	 */
	public Affine FrameToRegion(Affine a)
	{
		Point p = Frame().Origin();
		Point q = Region().Origin();
		Point t = Region().Scale();
		Arrow s = Frame().Scale();

		Factory f = a.Factory();
		Matrix x = f.Span();
		int r = x.Rows();
		
		
		Matrix m = Matrices.identity(r);
		
		m.set(2 * (p.X() - q.X()) / t.X(), 0, r - 1);
		m.set(2 * (p.Y() - q.Y()) / t.Y(), 1, r - 1);
		
		m.set(s.X() / t.X(), 0, 0);
		m.set(s.Y() / t.Y(), 1, 1);
				
		Matrix n = m.times(x);
		return f.create(n);
	}
		
	/**
	 * Maps an {@code Affine} from region to frame.
	 * 
	 * @param a  an affine object
	 * @return   a mapped object
	 * 
	 * 
	 * @see Affine
	 */
	public Affine RegionToFrame(Affine a)
	{		
		Point p = Frame().Origin();
		Point q = Region().Origin();
		Point t = Region().Scale();
		Arrow s = Frame().Scale();

		Factory f = a.Factory();
		Matrix x = f.Span();
		int r = x.Rows();
		
		
		Matrix m = Matrices.identity(r);
		
		m.set(2 * (q.X() - p.X()) / s.X(), 0, r - 1);
		m.set(2 * (q.Y() - p.Y()) / s.Y(), 1, r - 1);
		
		m.set(t.X() / s.X(), 0, 0);
		m.set(t.Y() / s.Y(), 1, 1);
		
		Matrix n = m.times(x);
		return f.create(n);
	}
		
	
	@Override
	public void frameTo(HyperCuboid c)
	{
		frame = (Rectangle) c.Bounds().Box();
	}
	
	@Override
	public void cropTo(HyperCuboid c)
	{
		region = (Rectangle) c.Bounds().Box();
	}
		
	@Override
	public Matrix Inverse(int dim)
	{
		Matrix m = Matrices.identity(dim);
		m.setOperator(Identity.Type());
		Affine a = RegionToFrame(m);
		if(a instanceof Matrix)
		{
			m = (Matrix) a;
		}
		
		return m;
	}
	
	@Override
	public Matrix Matrix(int dim)
	{
		Matrix m = Matrices.identity(dim);
		m.setOperator(Identity.Type());
		Affine a = FrameToRegion(m);
		if(a instanceof Matrix)
		{
			m = (Matrix) a;
		}

		return m;
	}

	@Override
	public Rectangle Region()
	{
		return region;
	}
	
	@Override
	public Rectangle Frame()
	{
		return frame;
	}
}