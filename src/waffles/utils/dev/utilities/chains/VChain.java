package waffles.utils.dev.utilities.chains;

import java.util.Iterator;

import waffles.utils.alg.lin.measure.vector.Vector;
import waffles.utils.dev.utilities.chains.queries.Normals;
import waffles.utils.dev.utilities.chains.queries.Vectors;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.utilities.Dimensional;
import waffles.utils.tools.collections.iterators.Interleaverator;
import waffles.utils.tools.collections.iterators.counters.IntegerCounter;
import waffles.utils.tools.patterns.properties.Countable;
import waffles.utils.tools.patterns.properties.Queryable;

/**
 * A {@code VChain} iterates over points in geometric shapes.
 *
 * @author Waffles
 * @since 17 Feb 2026
 * @version 1.1
 *
 * 
 * @see Countable
 * @see Dimensional
 * @see Queryable
 * @see Vector
 */
public interface VChain extends Countable, Dimensional, Queryable<Vector>
{
	/**
	 * A {@code VChain.Query} defines queries for a {@code VChain}.
	 *
	 * @author Waffles
	 * @since 17 Feb 2026
	 * @version 1.1
	 *
	 * 
	 * @see Queryable
	 * @see Vector
	 */
	@FunctionalInterface
	public static interface Query extends Queryable.Query<Vector>
	{
		/**
		 * Returns the target {@code VChain}.
		 * 
		 * @return  a vertex chain
		 * 
		 * 
		 * @see VChain
		 */
		public abstract VChain Chain();

		
		/**
		 * Iterates over the index of the {@code VChain}.
		 * 
		 * @return  an index iterator
		 * 
		 * 
		 * @see Iterator
		 */
		public default Iterator<Integer> Index()
		{
			int cnt = Chain().Count() - 1;
			return new IntegerCounter(cnt);
		}
		
		/**
		 * Iterates over a set of vectors of a {@code VChain}.
		 * 
		 * @return  a vector iterator
		 * 
		 * 
		 * @see Iterator
		 * @see Vector
		 */
		public default Iterator<Vector> Vectors()
		{
			return new Vectors(Chain(), Index());
		}

		/**
		 * Iterates over a set of normals of a {@code VChain}.
		 * 
		 * @return  a normal iterator
		 * 
		 * 
		 * @see Iterator
		 * @see Vector
		 */
		public default Iterator<Vector> Normals()
		{
			return new Normals(Chain(), Index());
		}
		
		
		/**
		 * Iterates over a set of vectors of a {@code VChain}.
		 * 
		 * @param idx  a vector index
		 * @return  a vector iterator
		 * 
		 * 
		 * @see Iterator
		 * @see Vector
		 */
		public default Iterator<Vector> Vectors(Iterator<Integer> idx)
		{
			return new Vectors(Chain(), idx);
		}

		/**
		 * Iterates over a set of normals of a {@code VChain}.
		 * 
		 * @param idx  a normal index
		 * @return  a normal iterator
		 * 
		 * 
		 * @see Iterator
		 * @see Vector
		 */
		public default Iterator<Vector> Normals(Iterator<Integer> idx)
		{
			return new Normals(Chain(), idx);
		}
		
	
		@Override
		public default Iterator<Vector> All()
		{
			return new Interleaverator<>(Vectors(), Normals());
		}
	}


	/**
	 * Returns a normal in the {@code VChain}.
	 * 
	 * @param idx  a normal index
	 * @return  a normal arrow
	 * 
	 * 
	 * @see Point
	 */
	public abstract Point Normal(int idx);
	
	/**
	 * Returns a vector in the {@code VChain}.
	 * 
	 * @param idx  a vector index
	 * @return  a point vector
	 * 
	 * 
	 * @see Point
	 */
	public abstract Point Vector(int idx);
	
	
	/**
	 * Returns a normal {@code Iterable} for the {@code VChain}.
	 * 
	 * @return  a normal iterable
	 * 
	 * 
	 * @see Iterable
	 * @see Vector
	 */
	public default Iterable<Vector> Normals()
	{
		return () -> Query().Normals();
	}
	
	/**
	 * Returns a vector {@code Iterable} for the {@code VChain}.
	 * 
	 * @return  a vector iterable
	 * 
	 * 
	 * @see Iterable
	 * @see Vector
	 */
	public default Iterable<Vector> Vectors()
	{
		return () -> Query().Vectors();
	}

	/**
	 * Returns an index {@code Iterable} for the {@code VChain}.
	 * 
	 * @return  an index iterable
	 */
	public default Iterable<Integer> Index()
	{
		return () -> Query().Index();
	}
	

	@Override
	public default Query Query()
	{
		return () -> this;
	}
}