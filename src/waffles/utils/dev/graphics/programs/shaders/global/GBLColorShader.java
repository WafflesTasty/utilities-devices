package waffles.utils.dev.graphics.programs.shaders.global;

import waffles.utils.dacs.utilities.color.Color;
import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.VariableShader;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf.UNFFloat;
import waffles.utils.tools.primitives.Array;

/**
 * A {@code GBLColorShader} defines a {@code VariableShader} with a color global.
 *
 * @author Waffles
 * @since Jan 6, 2024
 * @version 1.1
 * 
 * 
 * @see VariableShader
 */
public interface GBLColorShader extends VariableShader
{	
	/**
	 * Defines a color parameter label.
	 */
	public static String P_COLOR = "Color";
	
	/**
	 * A {@code Format} defines settings for a {@code GBLColorShader}.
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
		 * Changes the color of the {@code Format}.
		 * 
		 * @param c  a global color
		 * 
		 * 
		 * @see Color
		 */
		public default void setColor(Color c)
		{
			setColor(c.RGBA());
		}
		
		/**
		 * Changes the color of the {@code Format}.
		 * 
		 * @param rgba  global color values
		 */
		public default void setColor(float... rgba)
		{
			if(GBLColor() != null)
			{
				GBLColor().set(Array.cast.of(rgba));
			}
		}
		
		
		/**
		 * Indicates use of the color {@code GFXGlobal}.
		 * 
		 * @param s  a shader stage
		 * @return  {@code true} to use the global
		 * 
		 * 
		 * @see Stage
		 */
		public default boolean useGBLColor(Stage s)
		{
			return false;
		}
			
		/**
		 * Returns the color global of the {@code Format}.
		 * 
		 * @return  a color global
		 * 
		 * 
		 * @see GFXField
		 */
		public default GFXField<Float> GBLColor()
		{
			return null;
		}
		
		/**
		 * Returns the color uniform of the {@code Format}.
		 * 
		 * @return  a color uniform
		 * 
		 * 
		 * @see UNFFloat
		 */
		public default UNFFloat UNFColor()
		{
			return new UNFFloat(P_COLOR, GBLColor());
		}
	}
	

	@Override
	public abstract Format Format();
		
	@Override
	public default String Globals()
	{
		if(Format().useGBLColor(Stage()))
		{
			UNFFloat unf = Format().UNFColor();
			return unf.define(Stage());
		}
		
		return "";
	}
}