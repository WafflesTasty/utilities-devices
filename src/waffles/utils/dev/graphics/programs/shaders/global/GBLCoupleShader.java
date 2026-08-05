package waffles.utils.dev.graphics.programs.shaders.global;

import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.shaders.VariableShader;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLCouple;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Input;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Output;

/**
 * A {@code GBLCoupleShader} defines a {@code VariableShader} with {@code SLCouple} data.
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
		 * @param s  a shader stage
		 * @return   a couple array
		 * 
		 * 
		 * @see SLCouple
		 */
		public default SLCouple[] Couples(Stage s)
		{
			return new SLCouple[0];
		}
	}


	@Override
	public abstract Format Format();
	
	@Override
	public default String Output()
	{
		String src = "";
		Format fmt = Format();
		for(SLCouple c : fmt.Couples(Stage()))
		{
			Output o = c.output(Stage());
			src += o.define(Stage());
		}

		return src;
	}
	
	@Override
	public default String Input()
	{
		String src = "";
		Format fmt = Format();
		for(SLCouple c : fmt.Couples(Stage()))
		{
			Input i = c.input(Stage());
			src += i.define(Stage());
		}
		
		return src;
	}
	
	@Override
	public default String Body()
	{
		String src = "";
		Format fmt = Format();
		for(SLCouple c : fmt.Couples(Stage()))
		{
			src += "    " + c.connect(Stage()) + ";" + "\r\n";
		}
		
		return src;
	}
}