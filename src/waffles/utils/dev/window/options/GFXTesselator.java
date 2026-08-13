package waffles.utils.dev.window.options;

import waffles.utils.tools.patterns.basic.Resettable;

/**
 * A {@code GFXTesselator} provides tesselation options for {@code GFXGraphics}.
 * Tesselation allows you to subdivide vertex fragments into triangles.
 *
 * @author Waffles
 * @since 13 May 2020
 * @version 1.1
 * 
 * 
 * @see Resettable
 */
public interface GFXTesselator extends Resettable
{
	/**
	 * Changes the {@code GFXTesselator} vertex count.
	 * 
	 * @param count  a patch count
	 */
	public abstract void setVertexCount(int count);
	
	/**
	 * Changes the default inner level of the {@code GFXTesselator}.
	 * 
	 * @param level  a tesselation level
	 */
	public abstract void setInnerLevel(float... level);

	/**
	 * Changes the default outer level of the {@code GFXTesselator}.
	 * 
	 * @param level  a tesselation level
	 */
	public abstract void setOuterLevel(float... level);
}