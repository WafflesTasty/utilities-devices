package waffles.utils.dev.gfx.programs.shaders;

import waffles.utils.dev.gfx.programs.GFXShader.Stage;
import waffles.utils.dev.gfx.programs.shaders.scripts.vars.data.SLFloat;
import waffles.utils.dev.utilities.scripts.head.Bodied;
import waffles.utils.dev.utilities.scripts.head.Headed;
import waffles.utils.tools.patterns.properties.values.Sourced;

/**
 * A {@code VariableShader} defines a generic GLSL shader.
 * Its {@link #Source()} is defined as a sequence of abstract
 * methods which can be overridden to adapt the shader.
 *
 * @author Waffles
 * @since Jan 6, 2024
 * @version 1.1
 * 
 * 
 * @see Sourced
 * @see Bodied
 */
public interface VariableShader extends Bodied, Sourced<String>
{	
	/**
	 * Defines an {@code SLFloat} for {@code gl_Position}.
	 */
	public static SLFloat GL_POSITION = new SLFloat.Base(4, "gl_Position");
	
	/**
	 * A {@code Format} defines settings for a {@code VariableShader}.
	 *
	 * @author Waffles
	 * @since May 26, 2026
	 * @version 1.1
	 * 
	 * 
	 * @see Headed
	 */
	public static interface Format extends Headed
	{
		@Override
		public default String Header()
		{
			return "#version 450 core" + "\r\n";
		}
	}
	
	
	/**
	 * Returns a {@code VariableShader} stage.
	 * 
	 * @return  a shader type
	 * 
	 * 
	 * @see Stage
	 */
	public abstract Stage Stage();
		
	
	/**
	 * Returns the format of the {@code VariableShader}.
	 * 
	 * @return  a shader format
	 * 
	 * 
	 * @see Format
	 */
	public default Format Format()
	{
		return new Format(){};
	}
		
	/**
	 * Constructs the constants of the {@code VariableShader}.
	 * 
	 * @return  a constant string
	 */
	public default String Constants()
	{
		return "";
	}
	
	/**
	 * Constructs the functions of the {@code VariableShader}.
	 * 
	 * @return  a function string
	 */
	public default String Functions()
	{
		return "";
	}

	/**
	 * Constructs the variables of the {@code VariableShader}.
	 * 
	 * @return  a variable string
	 */
	public default String Globals()
	{
		return "";
	}

	
	/**
	 * Constructs the output of the {@code VariableShader}.
	 * 
	 * @return  an output string
	 */
	public abstract String Output();
	
	/**
	 * Constructs the input of the {@code VariableShader}.
	 * 
	 * @return  an input string
	 */
	public abstract String Input();
	
	/**
	 * Constructs the body of the {@code VariableShader}.
	 * 
	 * @return  a body string
	 */
	@Override
	public abstract String Body();

	
	@Override
	public default String Header()
	{
		return Format().Header();
	}

	@Override
	public default String Source()
	{
		String src = Header();

		
		src += "\r\n";
		src += Input();
		src += Output();
		src += Globals();
		src += Constants();
		src += Functions();
		
		src += "\r\n";
		src += "void main()" + "\r\n";
		src += "{" + "\r\n";

		src += Body();
		
		src += "}" + "\r\n";

		return src;
	}
}