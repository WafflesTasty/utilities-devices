package waffles.utils.dev.graphics.programs.shaders.scripts.funcs;

import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLFloat;
import waffles.utils.dev.utilities.scripts.Function;
import waffles.utils.dev.utilities.scripts.funcs.Parameter;
import waffles.utils.geom.utilities.Dimensional;

/**
 * A {@code Mixer} defines a {@code Function} for vector mixing.
 *
 * @author Waffles
 * @since 11 Jun 2025
 * @version 1.1
 *
 * 
 * @see Dimensional
 * @see Function
 */
public class Mixer implements Function, Dimensional
{
	/**
	 * Defines a {@code Mixer} function label.
	 */
	public static final String LABEL = "mixer";

	
	private int dim;
	private SLFloat var;
	private Parameter<?>[] pars;
	
	/**
	 * Creates a new {@code Mixer}.
	 * 
	 * @param v  a mixer variable
	 * @param d  a mixer dimension
	 * 
	 * @see SLFloat
	 */
	public Mixer(SLFloat v, int d)
	{
		var = v;
		dim = d;
		
		int n = var.Dimension();
		pars = new Parameter[n];
		for(int k = 0; k < n; k++)
		{
			pars[k] = new Parameter<>(SLType.FLOAT, d, "v" + k);
		}
	}

	/**
	 * Returns a {@code Mixer} call string.
	 * The variable is treated as an array.
	 * 
	 * @param v  a variable string
	 * @return   a call string
	 * 
	 * 
	 * @see SLVariable
	 */
	public String calls(SLVariable v)
	{
		int n = var.Dimension();
		
		
		String vars = "";
		for(int k = 0; k < n; k++)
		{
			if(0 < k)
				vars += ", ";
			vars += v.index(k);
		}
		
		return call(vars);
	}
	
		
	@Override
	public Parameter<?>[] Params()
	{
		return pars;
	}
	
	@Override
	public int Dimension()
	{
		return dim;
	}

	
	@Override
	public String Return()
	{
		return SLType.declare(SLType.FLOAT, dim);
	}
	
	@Override
	public String Label()
	{
		return LABEL + Dimension() + "D";
	}
	
	@Override
	public String Body()
	{
		int n = var.Dimension();
		
		
		String src = "";
		for(int k = 0; k < n; k++)
		{
			src += "    " + "float w" + k + " = ";
			src += var.get(k) + ";" + "\r\n";
		}
		
		src += "\r\n";
		src += "    " + "return ";
		for(int k = 0; k < n; k++)
		{
			if(k > 0)
				src += " + ";
			src += "w" + k + " * ";
			src += pars[k].Label();
		}
		
		src += ";" + "\r\n";
		return src;
	}
}