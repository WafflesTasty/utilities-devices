package waffles.utils.dev.utilities;

import waffles.utils.dev.window.GFXGraphics;

/**
 * A {@code Drawable} can draw using a {@code GFXGraphics} object.
 *
 * @author Waffles
 * @since 15 Oct 2021
 * @version 1.0
 */
@FunctionalInterface
public interface Drawable
{
	/**
	 * Draws the {@code Drawable} with {@code GFXGraphics}.
	 * 
	 * @param g  a graphics object
	 * 
	 * 
	 * @see GFXGraphics
	 */
	public abstract void draw(GFXGraphics g);
}