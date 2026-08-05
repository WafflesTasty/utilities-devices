package waffles.utils.dev.graphics.programs.shaders;

import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.opt.OPTFloat;

/**
 * A {@code FragmentShader} defines a {@code VariableShader} with an output color.
 * A {@code FragmentShader} is always the final stage of a {@code GFXProgram}.
 *
 * @author Waffles
 * @since 10 Jun 2025
 * @version 1.1
 *
 * 
 * @see VariableShader
 */
public interface FragmentShader extends VariableShader
{
	/**
	 * Defines a color parameter label.
	 */
	public static String P_COLOR = "Color";
	
	/**
	 * A {@code Format} defines settings for a {@code FragmentShader}.
	 *
	 * @author Waffles
	 * @since 10 Jun 2025
	 * @version 1.1
	 * 
	 * 
	 * @see VariableShader
	 */
	@FunctionalInterface
	public static interface Format extends VariableShader.Format
	{
		/**
		 * Returns a color output for the {@code Format}.
		 * 
		 * @param s  a shader stage
		 * @return   a color output
		 * 
		 * 
		 * @see OPTFloat
		 * @see Stage
		 */
		public abstract OPTFloat OPTColor(Stage s);
	}
	

	@Override
	public abstract Format Format();
	
	@Override
	public default String Output()
	{
		OPTFloat opt = Format().OPTColor(Stage());
		return "\r\n" + opt.define(Stage());
	}
	
	@Override
	public default Stage Stage()
	{
		return Stage.FRAGMENT;
	}
}