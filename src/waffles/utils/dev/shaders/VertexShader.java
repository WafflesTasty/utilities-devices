package waffles.utils.dev.shaders;

import waffles.utils.dev.shaders.global.GBLCoupleShader;
import waffles.utils.dev.shaders.global.GBLMatrixShader;
import waffles.utils.sys.memory.groups.GFXField;
import waffles.utils.sys.memory.shaders.GFXShader.Type;
import waffles.utils.sys.utilities.scripts.vars.Variable;
import waffles.utils.sys.utilities.scripts.vars.params.Inlet;
import waffles.utils.sys.utilities.scripts.vars.params.Uniform;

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
		 * Returns a matrix shader {@code GFXField}.
		 * 
		 * @return  a matrix field
		 * 
		 * 
		 * @see GFXField
		 */
		public abstract GFXField<Float> FLDMatrix();
		
		/**
		 * Indicates use of the matrix {@code GFXField}.
		 * 
		 * @param type  a shader type
		 * @return  {@code true} for a matrix field
		 */
		public default boolean useFLDMatrix(Type type)
		{
			return false;
		}
	
		/**
		 * Returns a matrix shader {@code Inlet}.
		 * 
		 * @param type  a shader type
		 * @return  a matrix inlet
		 * 
		 * 
		 * @see Inlet
		 */
		public default Inlet IPTMatrix(Type type)
		{
			return new Inlet(FLDMatrix(), P_MATRIX);
		}
	}

	
	/**
	 * Returns a vertex {@code Variable}.
	 * 
	 * @return  a vertex variable
	 * 
	 * 
	 * @see Variable
	 */
	public abstract Variable Vertex();

	@Override
	public abstract Format Format();
	
	
	@Override
	public default String Globals()
	{
		String src = GBLMatrixShader.super.Globals();
		if(Format().useFLDMatrix(Type()))
		{
			Inlet iMatrix = Format().IPTMatrix(Type());
			src += iMatrix.define(Type());		
		}
		
		return src;
	}

	@Override
	public default String Body()
	{
		String src = "    ";
		src += "gl_Position = ";
		
		if(Format().useGBLMatrix(Type()))
		{
			Uniform uMatrix = Format().UNFMatrix();
			src += uMatrix.Label() + " * ";
		}
		
		if(Format().useFLDMatrix(Type()))
		{
			Inlet iMatrix = Format().IPTMatrix(Type());
			src += iMatrix.Label() + " * ";
		}
		
		src += Vertex().Cast().to(4) + ";" + "\r\n";
		src += GBLCoupleShader.super.Body();
		
		return src;
	}

	@Override
	public default Type Type()
	{
		return Type.VERTEX;
	}
}