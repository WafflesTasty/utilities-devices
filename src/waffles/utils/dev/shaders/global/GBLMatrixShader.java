package waffles.utils.dev.shaders.global;

import waffles.utils.alg.lin.measure.matrix.Matrix;
import waffles.utils.dev.shaders.VariableShader;
import waffles.utils.dev.shaders.scripts.data.group.Uniform;
import waffles.utils.dev.shaders.scripts.data.group.unf.UNFMatrix;
import waffles.utils.sys.memory.groups.GFXGlobal;
import waffles.utils.sys.memory.shaders.GFXShader.Stage;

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
		 * Indicates matrix global use of the {@code Format}.
		 * 
		 * @param type  a shader type
		 * 
		 * @return  {@code true} to use the global
		 */
		public default boolean useGBLMatrix(Stage type)
		{
			return false;
		}
		
		/**
		 * Returns the matrix global of the {@code Format}.
		 * 
		 * @return  a matrix global
		 * 
		 * 
		 * @see GFXGlobal
		 * @see Matrix
		 */
		public default GFXGlobal<Matrix> GBLMatrix()
		{
			return null;
		}
		
		/**
		 * Returns the matrix uniform of the {@code Format}.
		 * 
		 * @return  a matrix uniform
		 * 
		 * 
		 * @see Uniform
		 */
		public default Uniform UNFMatrix()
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
			Uniform uMatrix = Format().UNFMatrix();
			return uMatrix.define(Stage());
		}
		
		return "";
	}
}