package waffles.utils.dev.utilities.scripts;

import waffles.utils.dev.graphics.shaders.groups.programs.GFXShader.Stage;
import waffles.utils.dev.utilities.scripts.funcs.Parameter;
import waffles.utils.dev.utilities.scripts.head.Bodied;
import waffles.utils.lang.utilities.patterns.Labelled;

/**
 * A {@code Function} defines a local function in a {@code GFXShader}.
 *
 * @author Waffles
 * @since 11 Jun 2025
 * @version 1.1
 *
 * 
 * @see Definitive
 * @see Labelled
 * @see Bodied
 */
public interface Function extends Bodied, Definitive, Labelled
{
	/**
	 * Returns the parameters of the {@code Function}.
	 * 
	 * @return  a parameter array
	 * 
	 * 
	 * @see Parameter
	 */
	public abstract Parameter<?>[] Params();

	
	/**
	 * Returns a variable call of the {@code Function}.
	 * 
	 * @param set  a labelled set
	 * @return     a call string
	 * 
	 * 
	 * @see Labelled
	 */
	public default String call(Labelled... set)
	{
		String vars = "";
		for(Labelled v : set)
		{
			if(!vars.isEmpty())
			{
				vars += ", ";
			}

			vars += v.Label();
		}
		
		return call(vars);
	}
	
	/**
	 * Returns a variable call of the {@code Function}.
	 * 
	 * @param vars  a variable string
	 * @return      a call string
	 */
	public default String call(String vars)
	{
		return Label() + "(" + vars + ")";
	}
		
	/**
	 * Returns the return of the {@code Function}.
	 * 
	 * @return  a return type
	 * 
	 * 
	 * @see String
	 */
	public default String Return()
	{
		return "void";
	}
			
	
	@Override
	public default String define(Stage s)
	{
		String src = "\r\n";
		src += Header() + "\r\n";
		src += "{" + "\r\n";
		src += Body();
		src += "}" + "\r\n";
		return src;
	}
	
	@Override
	public default String Header()
	{
		String src = "";
		for(Parameter<?> p : Params())
		{
			if(!src.isEmpty())
				src += ", ";
			else
			{
				src += Return() + " ";
				src += Label() + "(";
			}

			src += p.declare();
		}
		return src + ")";
	}
	
	@Override
	public default String Body()
	{
		return "";
	}
}