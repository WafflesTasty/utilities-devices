package waffles.utils.dev.shaders;

import waffles.utils.dev.shaders.global.GBLCoupleShader;
import waffles.utils.dev.shaders.global.GBLMatrixShader;
import waffles.utils.dev.shaders.scripts.vars.binds.Inlet;
import waffles.utils.dev.shaders.scripts.vars.binds.Uniform;
import waffles.utils.dev.shaders.scripts.vars.binds.ipt.IPTMatrix;
import waffles.utils.dev.shaders.scripts.vars.data.SLFloat;
import waffles.utils.sys.memory.shaders.GFXShader.Stage;

/**
 * A {@code VertexShader} defines a bare-bones interface for a vertex shader.
 * A vector input can be multiplied with a local and global matrix, while
 * additional data can be passed to the next stage as a {@code Couple}.
 *
 * @author Waffles
 * @since Jan 6, 2024
 * @version 1.1
 * 
 * 
 * @see GBLCoupleShader
 * @see GBLMatrixShader
 */
public interface VertexShader extends GBLCoupleShader, GBLMatrixShader
{	
	/**
	 * Defines a matrix {@code GFXField} label.
	 */
	public static final String P_MATRIX = "Matrix";
	/**
	 * Defines an OpenGL {@code gl_Position} label.
	 */
	public static final String GL_POSITION = "gl_Position";
	
	/**
	 * A {@code Format} defines settings for a {@code VertexShader}.
	 *
	 * @author Waffles
	 * @since 19 Feb 2020
	 * @version 1.1
	 * 
	 * 
	 * @see GBLCoupleShader
	 * @see GBLMatrixShader
	 */
	public static interface Format extends GBLCoupleShader.Format, GBLMatrixShader.Format
	{
		/**
		 * Indicates use of the matrix {@code Input}.
		 * 
		 * @param s  a shader stage
		 * @return  {@code true} for a matrix field
		 */
		public default boolean useFLDMatrix(Stage s)
		{
			return false;
		}
	
		/**
		 * Returns a matrix shader {@code Input}.
		 * 
		 * @param s  a shader stage
		 * @return   a matrix input
		 * 
		 * 
		 * @see IPTMatrix
		 * @see Stage
		 */
		public abstract IPTMatrix IPTMatrix(Stage s);
	}

	
	/**
	 * Returns a vertex {@code SLFloat}.
	 * 
	 * @return  a vertex variable
	 * 
	 * 
	 * @see SLFloat
	 */
	public abstract SLFloat Vertex();

	@Override
	public abstract Format Format();

	
	@Override
	public default Stage Stage()
	{
		return Stage.VERTEX;
	}
	
	@Override
	public default String Globals()
	{
		String src = GBLMatrixShader.super.Globals();
		if(Format().useFLDMatrix(Stage()))
		{
			Inlet iMatrix = Format().IPTMatrix(Stage());
			src += iMatrix.define(Stage());		
		}
		
		return src;
	}

	@Override
	public default String Body()
	{
		String src = "    ";
		src += GL_POSITION + " = ";
		
		if(Format().useGBLMatrix(Stage()))
		{
			Uniform uMatrix = Format().UNFMatrix();
			src += uMatrix.Label() + " * ";
		}
		
		if(Format().useFLDMatrix(Stage()))
		{
			Inlet iMatrix = Format().IPTMatrix(Stage());
			src += iMatrix.Label() + " * ";
		}
		
		src += Vertex().complete(1.0f) + ";" + "\r\n";
		src += GBLCoupleShader.super.Body();
		
		return src;
	}
}