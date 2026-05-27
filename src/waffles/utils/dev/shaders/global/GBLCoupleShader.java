package waffles.utils.dev.shaders.global;

import waffles.utils.dev.shaders.VariableShader;
import waffles.utils.sys.memory.shaders.GFXShader.Stage;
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
		public default Couple[] Couples(Stage type)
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
		for(Couple c : fmt.Couples(Stage()))
		{
			Outlet o = c.output(Stage());
			src += o.define(Stage());
		}

		return src;
	}
	
	@Override
	public default String Input()
	{
		String src = "";
		Format fmt = Format();
		for(Couple c : fmt.Couples(Stage()))
		{
			Inlet i = c.input(Stage());
			src += i.define(Stage());
		}
		
		return src;
	}
	
	@Override
	public default String Body()
	{
		String src = "";
		Format fmt = Format();
		for(Couple c : fmt.Couples(Stage()))
		{
			src += "    " + c.connect(Stage()) + ";" + "\r\n";
		}
		
		return src;
	}
}