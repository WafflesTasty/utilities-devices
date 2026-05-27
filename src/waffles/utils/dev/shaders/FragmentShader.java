package waffles.utils.dev.shaders;

import waffles.utils.sys.memory.shaders.GFXShader.Stage;
import waffles.utils.sys.utilities.scripts.vars.params.Outlet;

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
		 * @param type  a shader type
		 * @return  a color output
		 * 
		 * 
		 * @see Outlet
		 * @see Stage
		 */
		public abstract Outlet OPTColor(Stage type);
	}
	

	@Override
	public abstract Format Format();
	
	@Override
	public default String Output()
	{
		Outlet opt = Format().OPTColor(Stage());
		return opt.define(Stage());
	}
	
	@Override
	public default Stage Stage()
	{
		return Stage.FRAGMENT;
	}
}