package waffles.utils.dev.graphics.programs.shaders;

import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.shaders.global.GBLCoupleShader;

/**
 * A {@code ControlShader} defines a {@code VariableShader} for tesselation control.
 *
 * @author Waffles
 * @since 10 Jun 2025
 * @version 1.1
 *
 * 
 * @see GBLCoupleShader
 */
public interface ControlShader extends GBLCoupleShader
{
	/**
	 * Defines an OpenGL {@code gl_InvocationID} label.
	 */
	public static final String GL_INVOCATIONID = "gl_InvocationID";
	
	/**
	 * A {@code Format} defines settings for a {@code ControlShader}.
	 *
	 * @author Waffles
	 * @since 18 Feb 2020
	 * @version 1.0
	 * 
	 * 
	 * @see GBLCoupleShader
	 */
	public static interface Format extends GBLCoupleShader.Format
	{		
		/**
		 * Returns the {@code Shader} vertex count.
		 * 
		 * @return  a vertex count
		 */
		public abstract int VertexCount();
	}


	@Override
	public abstract Format Format();
	
	@Override
	public default String Header()
	{
		int v = Format().VertexCount();
		String src = GBLCoupleShader.super.Header();
		src += "layout (vertices = " + v + ") out;";
		src += "\r\n";
		return src;
	}
	
	@Override
	public default Stage Stage()
	{
		return Stage.TES_CONTROL;
	}
}