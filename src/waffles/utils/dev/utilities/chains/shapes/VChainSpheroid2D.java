package waffles.utils.dev.utilities.chains.shapes;

import waffles.utils.dev.utilities.chains.VChain;
import waffles.utils.geom.shapes.convex.axial.sphere.HyperSpheroid2D;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.tools.primitives.Floats;

/**
 * A {@code VChainSpheroid2D} defines a {@code VChain} for a {@code HyperSpheroid2D}.
 *
 * @author Waffles
 * @since 17 Feb 2026
 * @version 1.1
 *
 * 
 * @see VChain
 */
public class VChainSpheroid2D implements VChain
{
	/**
	 * Defines a default vertex count.
	 */
	public static int DEF_COUNT = 32;
	
	
	private int cnt;
	private HyperSpheroid2D src;
	private Iterable<Integer> idx;
	
	/**
	 * Creates a new {@code VChainSpheroid2D}.
	 * 
	 * @param s  a spheroid shape
	 * 
	 * 
	 * @see HyperSpheroid2D
	 */
	public VChainSpheroid2D(HyperSpheroid2D s)
	{
		this(s, DEF_COUNT);
	}
	
	/**
	 * Creates a new {@code VChainSpheroid2D}.
	 * 
	 * @param s  a spheroid shape
	 * @param c  a vertex count
	 * 
	 * 
	 * @see HyperSpheroid2D
	 */
	public VChainSpheroid2D(HyperSpheroid2D s, int c)
	{
		this(s, c, null);
	}
	
	/**
	 * Creates a new {@code VChainSpheroid2D}.
	 * 
	 * @param s  a spheroid shape
	 * @param i  an index
	 * 
	 * 
	 * @see HyperSpheroid2D
	 * @see Iterable
	 */
	public VChainSpheroid2D(HyperSpheroid2D s, Iterable<Integer> i)
	{
		this(s, DEF_COUNT);
	}
	
	/**
	 * Creates a new {@code VChainSpheroid2D}.
	 * 
	 * @param s  a spheroid shape
	 * @param c  a vertex count
	 * @param i  an index
	 * 
	 * 
	 * @see HyperSpheroid2D
	 * @see Iterable
	 */
	public VChainSpheroid2D(HyperSpheroid2D s, int c, Iterable<Integer> i)
	{
		cnt = c;
		idx = i;
		src = s;
	}
			
	/**
	 * Returns a {@code HyperSpheroid2D}.
	 * 
	 * @return  a spheroid shape
	 * 
	 * 
	 * @see HyperSpheroid2D
	 */
	public HyperSpheroid2D Shape()
	{
		return src;
	}
	
	
	@Override
	public Iterable<Integer> Index()
	{
		if(idx == null)
		{
			return () -> Query().Index();
		}
		
		return idx;
	}
	
		
	@Override
	public Point Normal(int idx)
	{
		if(idx == Count())
		{
			return new Point(2);
		}
		
		float w = Shape().Width() / 2;
		float h = Shape().Height() / 2;

		float a = 2 * Floats.PI / Count();
		float x = Floats.cos(a * idx) * w;
		float y = Floats.sin(a * idx) * h;
		
		return new Point(x, y, 1f);
	}

	@Override
	public Point Vector(int idx)
	{
		return Normal(idx).plus(Shape().Origin());
	}
	
		
	@Override
	public int Dimension()
	{
		return Shape().Dimension();
	}
	
	@Override
	public int Count()
	{
		return cnt;
	}
}