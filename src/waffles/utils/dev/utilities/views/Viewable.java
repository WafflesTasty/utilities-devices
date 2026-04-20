package waffles.utils.dev.utilities.views;

/**
 * A {@code Viewable} provides access to a {@code Viewport}.
 *
 * @author Waffles
 * @since Jan 27, 2020
 * @version 1.0
 */
@FunctionalInterface
public interface Viewable
{
	/**
	 * Returns the viewport of the {@code Viewable}.
	 * 
	 * @return  a viewport
	 * 
	 * 
	 * @see Viewport
	 */
	public abstract Viewport Viewport();
}