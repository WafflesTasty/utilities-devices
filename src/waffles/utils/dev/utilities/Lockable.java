package waffles.utils.dev.utilities;

import waffles.utils.tools.patterns.properties.Immutable;

/**
 * A {@code Lockable} defines a boolean lock.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 * 
 * @see Immutable
 */
public interface Lockable extends Immutable
{
	/**
	 * A {@code Lockable.Mutable} can change its own lock.
	 *
	 * @author Waffles
	 * @since Jul 11, 2026
	 * @version 1.1
	 *
	 * 
	 * @see Immutable
	 * @see Lockable
	 */
	public static interface Mutable extends Lockable, Immutable.Mutable
	{
		/**
		 * Changes the lock of the {@code Lockable}.
		 * 
		 * @param lock  a lock state
		 */
		public abstract void setLock(boolean lock);
	}
	
	/**
	 * A {@code Lockable.Base} implements a basic {@code Lockable}.
	 *
	 * @author Waffles
	 * @since Jul 11, 2026
	 * @version 1.1
	 *
	 * 
	 * @see Lockable
	 */
	public static class Base implements Lockable.Mutable
	{
		private boolean isLocked;
		
		@Override
		public void setLock(boolean lock)
		{
			isLocked = lock;
		}
		
		@Override
		public boolean isLocked()
		{
			return isLocked;
		}
	}
	
	/**
	 * Returns the lock of the {@code Lockable}.
	 * 
	 * @return  a lock state
	 */
	public abstract boolean isLocked();
}