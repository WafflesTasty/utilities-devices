package waffles.utils.dev.utilities.scripts.funcs;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVector;
import waffles.utils.lang.utilities.patterns.Labelled;

/**
 * A {@code Parameter} is used to construct a {@code Function}.
 *
 * @author Waffles
 * @since Jun 7, 2026
 * @version 1.1
 *
 * 
 * @param <N>  a data type
 * @see SLVariable
 * @see SLVector
 * @see Number
 */
public class Parameter<N extends Number> extends SLVariable.Base implements SLVector<Number>
{
	/**
	 * A {@code Route} defines a {@code Parameter} direction.
	 *
	 * @author Waffles
	 * @since Jun 7, 2026
	 * @version 1.1
	 *
	 * 
	 * @see Labelled
	 */
	public static enum Route implements Labelled
	{
		/**
		 * A value copied into the parameter.
		 */
		IN("in"),
		/**
		 * A value copied in and out the parameter.
		 */
		INOUT("inout"),
		/**
		 * A value copied out of the parameter.
		 */
		OUT("out");
		
		
		private String label;
		
		private Route(String l)
		{
			label = l;
		}
		
		@Override
		public String Label()
		{
			return label;
		}
	}
	
	
	private Route route;
	
	/**
	 * Creates a new {@code Parameter}.
	 * 
	 * @param t  a data type
	 * @param d  a data dimension
	 * @param l  a data label
	 * @param r  a data route
	 * 
	 * 
	 * @see SLType
	 * @see Route
	 */
	public Parameter(SLType t, int d, String l, Route r)
	{
		super(t, d, l);
		route = r;
	}
	
	/**
	 * Creates a new {@code Parameter}.
	 * 
	 * @param t  a data type
	 * @param d  a data dimension
	 * @param l  a data label
	 * 
	 * 
	 * @see SLType
	 */
	public Parameter(SLType t, int d, String l)
	{
		this(t, d, l, Route.IN);
	}
	
	/**
	 * Returns a {@code Parameter} route.
	 * 
	 * @return  a route
	 * 
	 * 
	 * @see Route
	 */
	public Route Route()
	{
		return route;
	}
	
	
	@Override
	public String declare()
	{
		return Route().Label() + " " + super.declare();
	}
}