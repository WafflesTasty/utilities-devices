package waffles.utils.dev.shaders;

import waffles.utils.sys.memory.shaders.GFXShader.Type;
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
	 */
	@FunctionalInterface
	public static interface Format
	{
		/**
		 * Returns a color output for the {@code Format}.
		 * 
		 * @param type  a shader type
		 * @return  a color output
		 * 
		 * 
		 * @see Outlet
		 * @see Type
		 */
		public abstract Outlet OPTColor(Type type);
	}
	
	
	/**
	 * Returns the {@code FragmentShader} format.
	 * 
	 * @return  a shader format
	 * 
	 * 
	 * @see Format
	 */
	public abstract Format Format();
	

	@Override
	public default String Output()
	{
		Outlet opt = Format().OPTColor(Type());
		return opt.define(Type());
	}
	
	@Override
	public default Type Type()
	{
		return Type.FRAGMENT;
	}
}