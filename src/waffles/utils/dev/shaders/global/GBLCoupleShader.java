package waffles.utils.dev.shaders.global;

import waffles.utils.dev.shaders.VariableShader;
import waffles.utils.sys.memory.shaders.GFXShader.Type;
import waffles.utils.sys.utilities.scripts.vars.Couple;
import waffles.utils.sys.utilities.scripts.vars.params.Inlet;
import waffles.utils.sys.utilities.scripts.vars.params.Outlet;

/**
 * A {@code GBLCoupleShader} defines a {@code VariableShader} with {@code Couple} data.
 *
 * @author Waffles
 * @since Jan 6, 2024
 * @version 1.1
 * 
 * 
 * @see VariableShader
 */
public interface GBLCoupleShader extends VariableShader
{	
	/**
	 * A {@code Format} defines settings for a {@code GBLCoupleShader}.
	 *
	 * @author Waffles
	 * @since 22 Jun 2025
	 * @version 1.1
	 * 
	 * 
	 * @see VariableShader
	 */
	public static interface Format extends VariableShader.Format
	{
		/**
		 * Returns the couples of the {@code Format}.
		 * 
		 * @param type  a shader type
		 * @return  a couple array
		 * 
		 * 
		 * @see Couple
		 */
		public default Couple[] Couples(Type type)
		{
			return new Couple[0];
		}
	}


	@Override
	public abstract Format Format();
	
	@Override
	public default String Output()
	{
		String src = "";
		Format fmt = Format();
		for(Couple c : fmt.Couples(Type()))
		{
			Outlet o = c.output(Type());
			src += o.define(Type());
		}

		return src;
	}
	
	@Override
	public default String Input()
	{
		String src = "";
		Format fmt = Format();
		for(Couple c : fmt.Couples(Type()))
		{
			Inlet i = c.input(Type());
			src += i.define(Type());
		}
		
		return src;
	}
	
	@Override
	public default String Body()
	{
		String src = "";
		Format fmt = Format();
		for(Couple c : fmt.Couples(Type()))
		{
			src += "    " + c.connect(Type()) + ";" + "\r\n";
		}
		
		return src;
	}
}