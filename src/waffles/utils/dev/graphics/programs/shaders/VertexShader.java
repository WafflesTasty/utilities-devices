package waffles.utils.dev.graphics.programs.shaders;

import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.shaders.global.GBLCoupleShader;
import waffles.utils.dev.graphics.programs.shaders.global.GBLMatrixShader;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Input;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Uniform;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.ipt.IPTMatrix;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLFloat;

/**
 * A {@code VertexShader} defines a bare-bones interface for a vertex shader.
 * A vector input can be multiplied with a local and global matrix, while
 * additional data can be passed to the next stage as a {@code SLCouple}.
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
			Input iMatrix = Format().IPTMatrix(Stage());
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
			Uniform unf = Format().UNFMatrix();
			src += unf.Label() + " * ";
		}
		
		if(Format().useFLDMatrix(Stage()))
		{
			Input ipt = Format().IPTMatrix(Stage());
			src += ipt.Label() + " * ";
		}
		
		src += Vertex().complete(1.0f) + ";" + "\r\n";
		src += GBLCoupleShader.super.Body();
		
		return src;
	}
}