package waffles.utils.dev.utilities.chains.shapes.spheroid;

import java.util.Iterator;

import waffles.utils.tools.primitives.Integers;

/**
 * A {@code TriangleIndex} defines an index for a {@code VChainSpheroid2D}.
 *
 * @author Waffles
 * @since 24 Feb 2026
 * @version 1.1
 *
 * 
 * @see Iterator
 */
public class TriangleIndex implements Iterator<Integer>
{
	private int next, last, add, mod, sub;
	
	/**
	 * Creates a new {@code TriangleIndex}.
	 * 
	 * @param min  a minimum index
	 * @param max  a maximum index
	 * @param m   an index modulus
	 * @param s   a sub modulus
	 */
	public TriangleIndex(int min, int max, int m, int s)
	{
		next = min;
		last = max;
		
		mod = m;
		sub = s;
	}


	@Override
	public boolean hasNext()
	{
		return next <= last;
	}

	@Override
	public Integer next()
	{
		int curr = Integers.mod(next + add, mod);
		add = Integers.mod(++add, sub);
		if(add == 0)
		{
			curr = mod;
			next++;
		}
		
		return curr;
	}
}