package waffles.utils.dev.utilities;

import waffles.utils.tools.patterns.properties.Immutable;

/**
 * A {@code Focusable} defines a focus object.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 * 
 * @param <O>  a focus type
 * @see Lockable
 */
public interface Focusable<O> extends Lockable
{
	/**
	 * A {@code Focusable.Mutable} can change its own focus.
	 *
	 * @author Waffles
	 * @since Jul 11, 2026
	 * @version 1.1
	 *
	 * 
	 * @param <O>  a focus type
	 * @see Immutable
	 * @see Focusable
	 */
	public static interface Mutable<O> extends Focusable<O>, Lockable.Mutable
	{
		/**
		 * Changes the focus of the {@code Focusable}.
		 * 
		 * @param focus  a focus object
		 */
		public abstract void setFocus(O focus);
	}
	
	/**
	 * A {@code Focusable.Base} implements a basic {@code Focusable}.
	 *
	 * @author Waffles
	 * @since Jul 11, 2026
	 * @version 1.1
	 *
	 * 
	 * @param <O>  a focus type
	 * @see Focusable
	 * @see Lockable
	 */
	public static class Base<O> extends Lockable.Base implements Focusable.Mutable<O>
	{
		private O focus;
		
		@Override
		public void setFocus(O f)
		{
			focus = f;
		}
		
		@Override
		public O Focus()
		{
			return focus;
		}
	}
	
	/**
	 * Returns the focus of the {@code Focusable}.
	 * 
	 * @return  a focus object
	 */
	public abstract O Focus();
}