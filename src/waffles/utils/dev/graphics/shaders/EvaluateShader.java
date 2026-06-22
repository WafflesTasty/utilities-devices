package waffles.utils.dev.graphics.shaders;

import waffles.utils.dev.graphics.shaders.groups.programs.GFXShader.Stage;
import waffles.utils.geom.utilities.Dimensional;
import waffles.utils.lang.utilities.patterns.Labelled;

/**
 * An {@code EvaluateShader} defines a {@code VariableShader} that performs tesselation evaluation.
 *
 * @author Waffles
 * @since Jun 8, 2026
 * @version 1.1
 *
 * 
 * @see VariableShader
 */
public interface EvaluateShader extends VariableShader
{
	/**
	 * A {@code Format} defines settings for an {@code EvaluateShader}.
	 *
	 * @author Waffles
	 * @since 10 Jun 2025
	 * @version 1.1
	 * 
	 * 
	 * @see VariableShader
	 */
	public static interface Format extends VariableShader.Format
	{
		/**
		 * Returns a tesselation {@code Spacing}.
		 * 
		 * @return  a tesselation spacing
		 * 
		 * 
		 * @see Spacing
		 */
		public default Spacing Spacing()
		{
			return Spacing.EQUAL;
		}
		
		/**
		 * Returns a tesselation {@code Patch}.
		 * 
		 * @return  a tesselation patch
		 * 
		 * 
		 * @see Patch
		 */
		public default Patch Patch()
		{
			return Patch.TRIANGLES;
		}
	}
	
	/**
	 * A {@code Patch} defines a patch type for an {@code EvaluateShader}.
	 *
	 * @author Waffles
	 * @since 11 Jun 2025
	 * @version 1.1
	 *
	 * 
	 * @see Dimensional
	 * @see Labelled
	 */
	public static enum Patch implements Dimensional, Labelled
	{
		/**
		 * A triangle patch with three points.
		 */
		TRIANGLES("triangles", 3),
		/**
		 * A line patch with two points.
		 */
		LINES("isolines", 2);

		
		private int dim;
		private String label;
		
		Patch(String l, int d)
		{
			label = l;
			dim = d;
		}
		
		
		@Override
		public int Dimension()
		{
			return dim;
		}
		
		@Override
		public String Label()
		{
			return label;
		}
	}
	
	/**
	 * A {@code Spacing} defines spacing for an {@code EvaluateShader}.
	 *
	 * @author Waffles
	 * @since 11 Jun 2025
	 * @version 1.1
	 * 
	 * 
	 * @see Labelled
	 */
	public static enum Spacing implements Labelled
	{
		/**
		 * Points are kept at equal distance.
		 */
		EQUAL("equal_spacing"),
		/**
		 * Always generate an even set of segments.
		 */
		EVEN("fractional_even_spacing"),
		/**
		 * Always generate an odd set of segments.
		 */
		ODD("fractional_odd_spacing");
		
		
		private String label;
		
		private Spacing(String l)
		{
			label = l;
		}
		
		@Override
		public String Label()
		{
			return label;
		}
	}

	
	@Override
	public abstract Format Format();

	@Override
	public default String Header()
	{
		Spacing s = Format().Spacing();
		Patch p = Format().Patch();
		
		
		String src = Format().Header();
		src += "layout (" + p.Label() + ", ";
		src += s.Label() + ", ccw) in";
		src += ";" + "\r\n";
		return src;
	}
	
	@Override
	public default Stage Stage()
	{
		return Stage.TES_EVAL;
	}
}
