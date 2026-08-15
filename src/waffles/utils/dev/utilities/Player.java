package waffles.utils.dev.utilities;

/**
 * A {@code Player} enum defines all types of {@code SpeedEvent}.
 *
 * @author Waffles
 * @since 20 Apr 2024
 * @version 1.1
 */
public enum Player
{
	/**
	 * Interrupts a pulse.
	 */
	PAUSE,
	/**
	 * Resumes a pulse.
	 */
	PLAY,
	/**
	 * Steps a pulse.
	 */
	STEP,
	/**
	 * Stops a pulse.
	 */
	STOP;
}