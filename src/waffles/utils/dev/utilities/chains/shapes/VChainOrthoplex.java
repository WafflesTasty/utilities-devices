package waffles.utils.dev.utilities.chains.shapes;

import waffles.utils.alg.lin.measure.vector.Vector;
import waffles.utils.alg.lin.measure.vector.Vectors;
import waffles.utils.dev.utilities.chains.VChain;
import waffles.utils.geom.shapes.convex.axial.sphere.HyperSpheroid;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.tools.collections.iterators.ArrayIterator;

/**
 * A {@code VChainOrthoplex} defines a {@code VChain} for an {@code Octahedron}.
 *
 * @author Waffles
 * @since 17 Feb 2026
 * @version 1.1
 *
 * 
 * @see VChain
 */
public class VChainOrthoplex implements VChain
{
	private Integer[] idx;
	private HyperSpheroid src;
	
	/**
	 * Creates a new {@code VChainOrthoplex}.
	 * 
	 * @param s  a spherical shape
	 * @param i  an index array
	 * 
	 * 
	 * @see HyperSpheroid
	 */
	public VChainOrthoplex(HyperSpheroid s, Integer... i)
	{
		idx = i;
		src = s;
	}
		
	/**
	 * Returns a {@code HyperSpheroid} shape.
	 * 
	 * @return  a spheroid shape
	 * 
	 * 
	 * @see HyperSpheroid
	 */
	public HyperSpheroid Shape()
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
		
		return () -> new ArrayIterator<>(idx);
	}
	
		
	@Override
	public Point Normal(int idx)
	{
		int k = idx / 2;
		int n = Dimension();
		
		Point s = Shape().Scale();
		Vector v = Vectors.create(n);
		if(idx % 2 == 0)
			v.set(+s.aff(k), k);
		else
			v.set(-s.aff(k), k);			
		
		return new Point(v, 1f);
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
		return 2 * Dimension();
	}
}