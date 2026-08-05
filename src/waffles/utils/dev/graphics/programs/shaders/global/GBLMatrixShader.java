package waffles.utils.dev.graphics.programs.shaders.global;

import waffles.utils.alg.lin.measure.matrix.Matrix;
import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.VariableShader;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf.UNFMatrix;

/**
 * A {@code GBLMatrixShader} defines a {@code VariableShader} with a matrix global.
 *
 * @author Waffles
 * @since Jan 6, 2024
 * @version 1.1
 * 
 * 
 * @see VariableShader
 */
public interface GBLMatrixShader extends VariableShader
{		
	/**
	 * Defines a matrix parameter label.
	 */
	public static String P_MATRIX = "Matrix";
	
	/**
	 * A {@code Format} defines settings for a {@code GBLMatrixShader}.
	 *
	 * @author Waffles
	 * @since 19 Feb 2020
	 * @version 1.1
	 * 
	 * 
	 * @see VariableShader
	 */
	public static interface Format extends VariableShader.Format
	{
		/**
		 * Indicates use of the matrix {@code GFXGlobal}.
		 * 
		 * @param s  a shader stage
		 * 
		 * @return  {@code true} to use the global
		 * 
		 * 
		 * @see Stage
		 */
		public default boolean useGBLMatrix(Stage s)
		{
			return false;
		}
		
		/**
		 * Returns the matrix global of the {@code Format}.
		 * 
		 * @return  a matrix global
		 * 
		 * 
		 * @see GFXField
		 * @see Matrix
		 */
		public default GFXField<Matrix> GBLMatrix()
		{
			return null;
		}
		
		/**
		 * Returns the matrix uniform of the {@code Format}.
		 * 
		 * @return  a matrix uniform
		 * 
		 * 
		 * @see UNFMatrix
		 */
		public default UNFMatrix UNFMatrix()
		{
			return new UNFMatrix(P_MATRIX, GBLMatrix());
		}
	}
	

	@Override
	public abstract Format Format();
	
	@Override
	public default String Globals()
	{
		if(Format().useGBLMatrix(Stage()))
		{
			UNFMatrix unf = Format().UNFMatrix();
			return unf.define(Stage());
		}
		
		return "";
	}
}