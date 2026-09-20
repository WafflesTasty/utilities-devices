package waffles.utils.dev.window.frames;

import waffles.utils.tools.patterns.properties.Immutable;

/**
 * A {@code GFXMatrix} defines an ndc matrix use.
 *
 * @author Waffles
 * @since Sep 12, 2026
 * @version 1.1
 *
 * 
 * @see Immutable
 */
public interface GFXMatrix extends Immutable
{
	/**
	 * A {@code GFXMatrix.Mutable} can change its own ndc matrix use.
	 *
	 * @author Waffles
	 * @since Sep 12, 2026
	 * @version 1.1
	 *
	 * 
	 * @see GFXMatrix
	 * @see Immutable
	 */
	public static interface Mutable extends GFXMatrix, Immutable.Mutable
	{
		/**
		 * Changes the {@code NDC} matrix use.
		 * 
		 * @param ndc  an ndc use
		 */
		public abstract void setNDC(boolean ndc);
	}
	
	/**
	 * Returns the {@code NDC} matrix use.
	 * 
	 * @return  an ndc use
	 */
	public abstract boolean useNDC();
}