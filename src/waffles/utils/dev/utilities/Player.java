package waffles.utils.dev.utilities;

import waffles.utils.phys.utilities.Steppable;
import waffles.utils.sets.utilities.Selection;

/**
 * A {@code Player} defines a media player control.
 *
 * @author Waffles
 * @since 20 Apr 2024
 * @version 1.1
 */
public enum Player
{
	/**
	 * Resumes a pulse.
	 */
	PLAY,
	/**
	 * Pauses a pulse.
	 */
	PAUSE,
	/**
	 * Steps a pulse.
	 */
	STEP,
	/**
	 * Stops a pulse.
	 */
	STOP;


	/**
	 * A {@code Player.Event} controls a {@code Steppable}.
	 *
	 * @author Waffles
	 * @since Sep 6, 2026
	 * @version 1.1
	 *
	 * 
	 * @see Selection
	 * @see Player
	 */
	@FunctionalInterface
	public static interface Event extends Selection<Player>
	{
		/**
		 * Returns a {@code Steppable} control.
		 * 
		 * @return  a steppable
		 * 
		 * 
		 * @see Steppable
		 */
		public abstract Steppable Control();
		
		
		@Override
		public default void select(Player p)
		{
			switch(p)
			{
			case PLAY:
				Control().run(); break;
			case STEP:
				Control().step(); break;
			case STOP:
			case PAUSE:
				Control().pause(); break;				
			default:
				break;
			}
		}
	}
}