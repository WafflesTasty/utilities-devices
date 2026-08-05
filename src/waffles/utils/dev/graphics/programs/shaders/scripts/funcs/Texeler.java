package waffles.utils.dev.graphics.programs.shaders.scripts.funcs;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVector;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf.UNFSampler;
import waffles.utils.dev.utilities.scripts.Function;
import waffles.utils.dev.utilities.scripts.funcs.Parameter;
import waffles.utils.geom.utilities.Dimensional;

/**
 * A {@code Texeler} defines a {@code Function} for texture mapping.
 *
 * @author Waffles
 * @since Jun 7, 2026
 * @version 1.1
 *
 * 
 * @see Dimensional
 * @see Function
 */
public class Texeler implements Function, Dimensional
{
	/**
	 * Defines a {@code Texeler} function label.
	 */
	public static final String LABEL = "texelFetch";
	
	
	private UNFSampler smp;
	
	/**
	 * Creates a new {@code Sampler}.
	 * 
	 * @param s  a sampler uniform
	 * 
	 * 
	 * @see UNFSampler
	 */
	public Texeler(UNFSampler s)
	{
		smp = s;
	}

	
	/**
	 * Returns a variable call of the {@code Sampler}.
	 * 
	 * @param i  an array index
	 * @param v  a coordinate variable
	 * @param l  a detail variable
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public String call(String i, SLVector<?> v, SLVector<?> l)
	{
		int d = Dimension();
		
		
		String vars = "";
		vars += smp.index(i) + ", ";
		vars += v.cast(SLType.INTEGER, d) + ", ";
		vars += l.cast(SLType.INTEGER, 1);
		return call(vars);
	}
	
	/**
	 * Returns a variable call of the {@code Sampler}.
	 * 
	 * @param i  an index variable
	 * @param v  a coordinate variable
	 * @param l  a detail variable
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public String call(SLVector<?> i, SLVector<?> v, SLVector<?> l)
	{
		int d = Dimension();
		
		
		String vars = "";
		vars += smp.index(i) + ", ";
		vars += v.cast(SLType.INTEGER, d) + ", ";
		vars += l.cast(SLType.INTEGER, 1);
		return call(vars);
	}
		
	/**
	 * Returns a variable call of the {@code Sampler}.
	 * 
	 * @param v  a script variable
	 * @param l  a detail variable
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public String call(SLVector<?> v, SLVector<?> l)
	{
		int d = Dimension();
		
		
		String vars = smp.Label() + ", ";
		vars += v.cast(SLType.INTEGER, d) + ", ";
		vars += l.cast(SLType.INTEGER, 1);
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
			new Parameter<>(SLType.INTEGER, d, "pos"),
			new Parameter<>(SLType.INTEGER, 1, "lod")
		};
	}
	
	@Override
	public int Dimension()
	{
		return smp.Dimension() + (smp.isAtlas() ? 1 : 0);
	}
}