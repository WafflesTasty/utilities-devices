package waffles.utils.dev.utilities.chains.shapes;

import waffles.utils.dev.utilities.chains.VChain;
import waffles.utils.geom.shapes.convex.hulls.Hull;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.tools.collections.iterators.ArrayIterator;

/**
 * A {@code VChainHull} defines a {@code VChain} for a {@code Hull}.
 *
 * @author Waffles
 * @since 17 Feb 2026
 * @version 1.1
 *
 * 
 * @see VChain
 */
public class VChainHull implements VChain
{
	private Hull src;
	private Integer[] idx;
	
	/**
	 * Creates a new {@code VChainHull}.
	 * 
	 * @param s  a cuboid shape
	 * @param i  an index array
	 * 
	 * 
	 * @see Hull
	 */
	public VChainHull(Hull s, Integer... i)
	{
		idx = i;
		src = s;
	}
		
	/**
	 * Returns a {@code Hull} shape.
	 * 
	 * @return  a hull shape
	 * 
	 * 
	 * @see Hull
	 */
	public Hull Shape()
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
		return Vector(idx).minus(Shape().Origin());
	}

	@Override
	public Point Vector(int idx)
	{
		return Shape().Factory().Point(idx);
	}
	
		
	@Override
	public int Dimension()
	{
		return Shape().Dimension();
	}
	
	@Override
	public int Count()
	{
		return Shape().Factory().Count();
	}
}