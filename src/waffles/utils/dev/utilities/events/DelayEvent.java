package waffles.utils.dev.utilities.events;

import waffles.utils.phys.utilities.events.SynchroEvent;
import waffles.utils.phys.utilities.events.pulse.Pulsing;
import waffles.utils.tools.primitives.Longs;

/**
 * A {@code DelayEvent} converts a variable time step to a fixed time step.
 * Its {{@link #Pulse()} maintains an internal clock which delays the event
 * with a fixed beat time through the {{@link #onPulse(long)} method.
 *
 * @author Waffles
 * @since 26 Feb 2026
 * @version 1.1
 *
 * 
 * @see SynchroEvent
 */
public interface DelayEvent extends SynchroEvent
{
	/**
	 * Returns the pulse of the {@code DelayEvent}.
	 * 
	 * @return  a pulse
	 * 
	 * 
	 * @see Pulsing
	 */
	public abstract Pulsing.Mutable Pulse();
	
	/**
	 * Pulses the {@code DelayEvent}.
	 * 
	 * @param beat  a beat time
	 */
	public abstract void onPulse(long beat);
	
	
	@Override
	public default void onUpdate(long time)
	{
		Pulsing.Mutable p = Pulse();
		
		
		p.addTime(time);
		long curr = p.Time();
		long beat = p.Beat();
		if(beat <= curr)
		{
			p.setTime(Longs.mod(curr, beat));
			onPulse(beat);
		}
	}
}