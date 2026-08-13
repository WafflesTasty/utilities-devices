package waffles.utils.dev.gfx.programs.shaders;

import waffles.utils.dev.gfx.programs.GFXShader.Stage;
import waffles.utils.geom.utilities.Dimensional;
import waffles.utils.lang.utilities.patterns.Labelled;

/**
 * A {@code GeometryShader} defines a {@code VariableShader} for geometry manipulation.
 *
 * @author Waffles
 * @since 10 Jun 2025
 * @version 1.1
 *
 * 
 * @see VariableShader
 */
public interface GeometryShader extends VariableShader
{
	/**
	 * A {@code Format} defines settings for a {@code GeometryShader}.
	 *
	 * @author Waffles
	 * @since 18 Feb 2020
	 * @version 1.0
	 * 
	 * 
	 * @see VariableShader
	 */
	public static interface Format extends VariableShader.Format
	{		
		/**
		 * Returns the {@code Shader} vertex count.
		 * 
		 * @return  a vertex count
		 */
		public abstract int VertexCount();
		
		/**
		 * Returns the {@code Shader} output mode.
		 * 
		 * @return  an output mode
		 * 
		 * 
		 * @see Mode
		 */
		public abstract Mode OutputMode();
		
		/**
		 * Returns the {@code Shader} input mode.
		 * 
		 * @return  an input mode
		 * 
		 * 
		 * @see Mode
		 */
		public abstract Mode InputMode();
	}
	
	/**
	 * A {@code Mode} defines {@code GeometryShader} modes.
	 *
	 * @author Waffles
	 * @since 11 Jun 2025
	 * @version 1.1
	 *
	 * 
	 * @see Dimensional
	 * @see Labelled
	 */
	public static enum Mode implements Dimensional, Labelled
	{
		/**
		 * A loop of lines.
		 */
		LINE_LOOP("line_loop", 3),
		/**
		 * A strip of lines.
		 */
		LINE_STRIP("line_strip", 4),
		/**
		 * A strip of lines with adjacent points.
		 */
		LINE_STRIP_ADJ("line_strip_adjacency", 6),
		/**
		 * A fan of triangles.
		 */
		TRIANGLE_FAN("triangle_fan", 4),
		/**
		 * A strip of triangles.
		 */
		TRIANGLE_STRIP("triangle_strip", 4),
		/**
		 * Triangles with adjacent points.
		 */
		TRIANGLES_ADJ("triangles_adjacency", 6),
		/**
		 * A strip of triangles with adjacent points.
		 */
		TRIANGLE_STRIP_ADJ("triangle_strip_adjacency", 6),
		/**
		 * Lines with adjacent points.
		 */
		LINES_ADJ("lines_adjacency", 4),
		/**
		 * Triangles.
		 */
		TRIANGLES("triangles", 3),
		/**
		 * Triangle patches.
		 */
		PATCHES("patches", 1),
		/**
		 * Isolated points.
		 */
		POINTS("points", 1),
		/**
		 * Lines with two points.
		 */
		LINES("lines", 2);

		
		private int dim;
		private String label;
		
		private Mode(String l, int d)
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
	

	@Override
	public abstract Format Format();
	
	@Override
	public default String Header()
	{
		int vCount = Format().VertexCount();
		Mode oMode = Format().OutputMode();
		Mode iMode = Format().InputMode();


		String src = "";		
		src += VariableShader.super.Header();
		src += "layout (" + iMode.Label() + ") in;" + "\r\n";
		src += "layout (" + oMode.Label() + ", max_vertices = " + vCount + ") out;" + "\r\n";
		return src;
	}
	
	@Override
	public default Stage Stage()
	{
		return Stage.GEOMETRY;
	}
}