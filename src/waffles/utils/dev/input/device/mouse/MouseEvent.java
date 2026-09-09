package waffles.utils.dev.input.device.mouse;

import waffles.utils.dev.input.InputEvent;
import waffles.utils.geom.shapes.fixed.Void;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spatial.maps.data.unary.Positioned2D;
import waffles.utils.alg.lin.measure.matrix.Matrices;
import waffles.utils.alg.lin.measure.matrix.Matrix;
import waffles.utils.alg.utilities.affine.Affine;
import waffles.utils.dev.input.InputDevice.Tool;

/**
 * A {@code MouseEvent} defines an {@code InputEvent} for a {@code MouseDevice}.
 *
 * @author Waffles
 * @since Oct 26, 2015
 * @version 1.0
 * 
 * 
 * @see Positioned2D
 * @see InputEvent
 * @see Affine
 */
public class MouseEvent implements Affine, Positioned2D, InputEvent
{
	/**
	 * A {@code Factory} generates affine {@code MouseEvent} maps.
	 *
	 * @author Waffles
	 * @since Apr 16, 2026
	 * @version 1.1
	 *
	 * 
	 * @see Affine
	 */
	public class Factory implements Affine.Factory
	{
		@Override
		public Affine create(Matrix... set)
		{
			Matrix m = Matrices.concat(set);
			if(m == null)
			{
				return null;
			}
			
			
			int n = m.Rows();
			if(n > 0)
			{
				Point p = Point.create(m.Column(0));
				return new MouseEvent(p, Delta(), Button());

			}
			
			return new Void(n);
		}
		
		@Override
		public Matrix Span()
		{
			return Origin().Factory().Span();
		}
	}
	
	
	private Point point;
	private Arrow delta;
	
	private MouseButton btn;
	
	/**
	 * Creates a new {@code MouseEvent}.
	 * 
	 * @param p  a cursor point
	 * @param d  a cursor delta
	 * @param b  a mouse button
	 * 
	 * 
	 * @see MouseButton
	 * @see Arrow
	 * @see Point
	 */
	public MouseEvent(Point p, Arrow d, MouseButton b)
	{
		delta = d;
		point = p;
		btn = b;
	}
	
	/**
	 * Creates a new {@code MouseEvent}.
	 * 
	 * @param x  a mouse x-coordinate
	 * @param y  a mouse y-coordinate
	 * @param u  a delta x-coordinate
	 * @param v  a delta y-coordinate
	 * @param b  a mouse button
	 */
	public MouseEvent(float x, float y, float u, float v, MouseButton b)
	{
		this(new Point(x, y, 1f), new Arrow(u, v), b);
	}
	
	/**
	 * Creates a new {@code MouseEvent}.
	 * 
	 * @param x  a mouse x-coordinate
	 * @param y  a mouse y-coordinate
	 * @param u  a delta x-coordinate
	 * @param v  a delta y-coordinate
	 */
	public MouseEvent(float x, float y, float u, float v)
	{
		this(x, y, u, v, MouseButton.NONE);
	}
	
	/**
	 * Creates a new {@code MouseEvent}.
	 * 
	 * @param x  a mouse x-coordinate
	 * @param y  a mouse y-coordinate
	 * @param b  a mouse button
	 * 
	 * 
	 * @see MouseButton
	 */
	public MouseEvent(float x, float y, MouseButton b)
	{
		this(x, y, 0f, 0f, b);
	}
	
	/**
	 * Creates a new {@code MouseEvent}.
	 * 
	 * @param x   a mouse x-coordinate
	 * @param y   a mouse y-coordinate
	 */
	public MouseEvent(float x, float y)
	{
		this(x, y, 0f, 0f);
	}
	
	/**
	 * Creates a new {@code MouseEvent}.
	 */
	public MouseEvent()
	{
		this(0f, 0f, 0f, 0f);
	}
	
	
	/**
	 * Returns the {@code MouseEvent} button.
	 * 
	 * @return  a mouse button
	 * 
	 * 
	 * @see MouseButton
	 */
	public MouseButton Button()
	{
		return btn;
	}
	
	/**
	 * Returns the {@code MouseEvent} delta arrow.
	 * 
	 * @return  a delta arrow
	 * 
	 * 
	 * @see Arrow
	 */
	public Arrow Delta()
	{
		return delta;
	}
	
	/**
	 * Returns the {@code MouseEvent} delta x.
	 * 
	 * @return  a delta x-coordinate
	 */
	public float DX()
	{
		return Delta().X();
	}

	/**
	 * Returns the {@code MouseEvent} delta y.
	 * 
	 * @return  a delta y-coordinate
	 */
	public float DY()
	{
		return Delta().Y();
	}
	
	
	@Override
	public Point Origin()
	{
		return point;
	}
	
	@Override
	public Factory Factory()
	{
		return new Factory();
	}
	
	@Override
	public Tool Tool()
	{
		return Tool.MOUSE;
	}
}