package waffles.utils.dev.utilities.chains.queries;

import java.util.Iterator;

import waffles.utils.alg.lin.measure.vector.Vector;
import waffles.utils.dev.utilities.chains.VChain;
import waffles.utils.geom.shapes.points.Point;

/**
 * The {@code Vectors} class iterates vectors in a {@code VChain}.
 *
 * @author Waffles
 * @since 17 Feb 2026
 * @version 1.1
 *
 * 
 * @see Iterator
 * @see Vector
 */
public class Vectors implements Iterator<Vector>
{
	private VChain chain;
	private Iterator<Integer> index;
	
	/**
	 * Creates new {@code Vectors}.
	 * 
	 * @param c  a vertex chain
	 * @param idx  an index
	 * 
	 * 
	 * @see Iterator
	 */
	public Vectors(VChain c, Iterator<Integer> idx)
	{
		index = idx;
		chain = c;
	}
	

	@Override
	public boolean hasNext()
	{
		return index.hasNext();
	}

	@Override
	public Vector next()
	{
		int idx = index.next();
		Point p = chain.Vector(idx);
		return p.Vector();
	}	
}