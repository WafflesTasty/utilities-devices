package waffles.utils.dev.window.options;

import waffles.utils.dacs.utilities.color.Color;
import waffles.utils.dev.gfx.programs.shaders.GeometryShader.Mode;
import waffles.utils.tools.patterns.basic.Clearable;
import waffles.utils.tools.patterns.basic.Resettable;

/**
 * A {@code GFXDrawTools} provides draw commands for {@code GFXGraphics}.
 * 
 * @author Waffles
 * @since 12 Mar 2025
 * @version 1.1
 * 
 * 
 * @see Resettable
 * @see Clearable
 */
public interface GFXDrawTools extends Clearable, Resettable
{	
	/**
	 * Draws vertices in order as they appear in the index buffer.
	 * Instancing is disabled through this command.
	 * 
	 * @param mode     a vertex draw mode
	 * @param vCount   a vertex draw count
	 * @param vFirst   a vertex draw offset
	 * @param vOffset  an index draw offset
	 * 
	 * 
	 * @see Mode
	 */
	public abstract void indices(Mode mode, int[] vCount, int[] vFirst, int[] vOffset);
			
	/**
	 * Draws vertices in order as they appear in the index buffer.
	 * Instancing is enabled through this command.
	 * 
	 * @param mode     a vertex draw mode
	 * @param vCount   a vertex draw count
	 * @param vFirst   a vertex draw offset
	 * @param vOffset  an index draw offset
	 * @param iCount   an instance draw count
	 * @param iOffset  an instance draw offset
	 * 
	 * 
	 * @see Mode
	 */
	public abstract void indices(Mode mode, int vCount, int vFirst, int vOffset, int iCount, int iOffset);
	
	/**
	 * Draws vertices in order as they appear in the index buffer.
	 * Instancing is enabled through this command, which is
	 * initiated at the beginning of the instance buffer.
	 * 
	 * @param mode     a vertex draw mode
	 * @param vCount   a vertex draw count
	 * @param vFirst   a vertex draw offset
	 * @param vOffset  an index draw offset
	 * @param iCount   an instance draw count
	 * 
	 * 
	 * @see Mode
	 */
	public default void indices(Mode mode, int vCount, int vFirst, int vOffset, int iCount)
	{
		indices(mode, vCount, vFirst, vOffset, iCount, 0);
	}
	
	/**
	 * Draws vertices in order as they appear in the index buffer.
	 * Instancing is disabled through this command.
	 * 
	 * @param mode     a vertex draw mode
	 * @param vCount   a vertex draw count
	 * @param vFirst   a vertex draw offset
	 * @param vOffset  an index draw offset
	 * 
	 * 
	 * @see Mode
	 */
	public default void indices(Mode mode, int vCount, int vFirst, int vOffset)
	{
		indices(mode, vCount, vFirst, vOffset, 0);
	}
	
	/**
	 * Draws vertices in order as they appear in the index buffer.
	 * Instancing is disabled through this command.
	 * 
	 * @param mode    a vertex draw mode
	 * @param vCount  a vertex draw count
	 * @param vFirst  a vertex draw offset
	 * 
	 * 
	 * @see Mode
	 */
	public default void indices(Mode mode, int vCount, int vFirst)
	{
		indices(mode, vCount, vFirst, 0);
	}
	
	/**
	 * Draws vertices in order as they appear in the index buffer.
	 * Instancing is disabled through this command, which is
	 * initiated at the beginning of the vertex buffer.
	 * 
	 * @param mode    a vertex draw mode
	 * @param vCount  a vertex draw count
	 * 
	 * 
	 * @see Mode
	 */
	public default void indices(Mode mode, int vCount)
	{
		indices(mode, vCount, 0);
	}
	
	
	/**
	 * Draws vertices in order as they appear in the vertex buffer.
	 * Instancing is disabled through this command.
	 * 
	 * @param mode    a vertex draw mode
	 * @param vCount  a vertex draw count
	 * @param vFirst  a vertex draw offset
	 * 
	 * 
	 * @see Mode
	 */
	public abstract void vertices(Mode mode, int[] vCount, int[] vFirst);
	
	/**
	 * Draws vertices in order as they appear in the vertex buffer.
	 * Instancing is enabled through this command.
	 * 
	 * @param mode     a vertex draw mode
	 * @param vCount   a vertex draw count
	 * @param vFirst   a vertex draw offset
	 * @param iCount   an instance draw count
	 * @param iOffset  an instance draw offset
	 * 
	 * 
	 * @see Mode
	 */
	public abstract void vertices(Mode mode, int vCount, int vFirst, int iCount, int iOffset);
	
	/**
	 * Draws vertices in order as they appear in the vertex buffer.
	 * Instancing is enabled through this command, which is
	 * initiated at the beginning of the instance buffer.
	 * 
	 * @param mode    a vertex draw mode
	 * @param vCount  a vertex draw count
	 * @param vFirst  a vertex draw offset
	 * @param iCount  an instance draw count
	 * 
	 * 
	 * @see Mode
	 */
	public default void vertices(Mode mode, int vCount, int vFirst, int iCount)
	{
		vertices(mode, vCount, vFirst, iCount, 0);
	}
	
	/**
	 * Draws vertices in order as they appear in the vertex buffer.
	 * Instancing is disabled through this command.
	 * 
	 * @param mode    a vertex draw mode
	 * @param vCount  a vertex draw count
	 * @param vFirst  a vertex draw offset
	 * 
	 * 
	 * @see Mode
	 */
	public default void vertices(Mode mode, int vCount, int vFirst)
	{
		vertices(mode, vCount, vFirst, 0);
	}
	
	/**
	 * Draws vertices in order as they appear in the vertex buffer.
	 * Instancing is disabled through this command, which is
	 * initiated at the beginning of the vertex buffer.
	 * 
	 * @param mode    a vertex draw mode
	 * @param vCount  a vertex draw count
	 * 
	 * 
	 * @see Mode
	 */
	public default void vertices(Mode mode, int vCount)
	{
		vertices(mode, vCount, 0);
	}

	
	/**
	 * Changes the {@code GFXDrawTools} color state.
	 * 
	 * @param e  a color state
	 */
	public abstract void setEnabled(boolean... e);

	/**
	 * Changes the {@code GFXDrawTools} constant.
	 * 
	 * @param c  a color constant
	 * 
	 * 
	 * @see Color
	 */
	public abstract void setConstant(Color c);
}