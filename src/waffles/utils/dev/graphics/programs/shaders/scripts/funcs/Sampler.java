package waffles.utils.dev.graphics.programs.shaders.scripts.funcs;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVector;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf.UNFSampler;
import waffles.utils.dev.utilities.scripts.Function;
import waffles.utils.dev.utilities.scripts.funcs.Parameter;
import waffles.utils.geom.utilities.Dimensional;

/**
 * A {@code Sampler} defines a {@code Function} for texture sampling.
 *
 * @author Waffles
 * @since Jun 7, 2026
 * @version 1.1
 *
 * 
 * @see Dimensional
 * @see Function
 */
public class Sampler implements Function, Dimensional
{
	/**
	 * Defines a {@code Sampler} function label.
	 */
	public static final String LABEL = "texture";
	
	
	private UNFSampler smp;
	
	/**
	 * Creates a new {@code Sampler}.
	 * 
	 * @param s  a sampler uniform
	 * 
	 * 
	 * @see UNFSampler
	 */
	public Sampler(UNFSampler s)
	{
		smp = s;
	}

	
	/**
	 * Returns a variable call of the {@code Sampler}.
	 * 
	 * @param i  an index string
	 * @param v  a coordinate vector
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public String call(String i, SLVector<?> v)
	{
		int d = Dimension();
		
		
		String vars = "";
		vars += smp.index(i) + ", ";
		vars += v.cast(SLType.FLOAT, d);
		return call(vars);
	}
	
	/**
	 * Returns a variable call of the {@code Sampler}.
	 * 
	 * @param i  an index vector
	 * @param v  a coordinate vector
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public String call(SLVector<?> i, SLVector<?> v)
	{
		int d = Dimension();
		
		
		String vars = "";
		vars += smp.index(i) + ", ";
		vars += v.cast(SLType.FLOAT, d);
		return call(vars);
	}
		
	/**
	 * Returns a variable call of the {@code Sampler}.
	 * 
	 * @param v  a coordinate vector
	 * @return   a call string
	 * 
	 * 
	 * @see SLVariable
	 */
	public String call(SLVariable v)
	{
		int d = Dimension();
		
		
		String vars = smp.Label() + ", ";
		vars += v.cast(SLType.FLOAT, d);
		return call(vars);
	}
	
	
	@Override
	public String Label()
	{
		return LABEL;
	}
	
	@Override
	public Parameter<?>[] Params()
	{		
		int d = Dimension();
		return new Parameter[]
		{
			new Parameter<>(SLType.SAMPLER, 1, "smp"),
			new Parameter<>(SLType.FLOAT, d, "pos")
		};
	}
	
	@Override
	public int Dimension()
	{
		return smp.Dimension() + (smp.isAtlas() ? 1 : 0);
	}
}