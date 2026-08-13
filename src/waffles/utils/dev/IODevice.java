package waffles.utils.dev;

import waffles.utils.dev.input.IOInput;
import waffles.utils.dev.memory.GFXMemory;
import waffles.utils.dev.network.IONetwork;
import waffles.utils.dev.sound.IOAudio;
import waffles.utils.dev.window.GFXWindow;
import waffles.utils.phys.utilities.events.SynchroEvent;

/**
 * An {@code IODevice} is a generic user device split into parts.
 *
 * @author Waffles
 * @since Aug 10, 2026
 * @version 1.1
 * 
 * 
 * @see SynchroEvent
 */
public interface IODevice extends SynchroEvent
{
	/**
	 * A {@code Settings} defines settings for an {@code IODevice}.
	 *
	 * @author Waffles
	 * @since Aug 11, 2026
	 * @version 1.1
	 */
	public static interface Settings
	{	
		/**
		 * Returns {@code IOInput} settings.
		 * 
		 * @return  input settings
		 * 
		 * 
		 * @see IOInput
		 */
		public abstract IOInput.Settings Input();
		
		/**
		 * Returns {@code IONetwork} settings.
		 * 
		 * @return  network settings
		 * 
		 * 
		 * @see IONetwork
		 */
		public abstract IONetwork.Settings Network();
		
		/**
		 * Returns {@code GFXWindow} settings.
		 * 
		 * @return  window settings
		 * 
		 * 
		 * @see GFXWindow
		 */
		public abstract GFXWindow.Settings Window();
		
		/**
		 * Returns {@code IOAudio} settings.
		 * 
		 * @return  audio settings
		 * 
		 * 
		 * @see IOAudio
		 */
		public abstract IOAudio.Settings Audio();
	}
	
	
	/**
	 * Returns an {@code IODevice} audio.
	 * 
	 * @return  a device audio
	 * 
	 * 
	 * @see IOAudio
	 */
	public abstract IOAudio Audio();
	
	/**
	 * Returns an {@code IODevice} memory.
	 * 
	 * @return  a device memory
	 * 
	 * 
	 * @see GFXMemory
	 */
	public abstract GFXMemory Memory();
	
	/**
	 * Returns an {@code IODevice} network.
	 * 
	 * @return  a device network
	 * 
	 * 
	 * @see IONetwork
	 */
	public abstract IONetwork Network();
	
	/**
	 * Returns an {@code IODevice} window.
	 * 
	 * @return  a device window
	 * 
	 * 
	 * @see GFXWindow
	 */
	public abstract GFXWindow Window();
	
	/**
	 * Returns an {@code IODevice} input.
	 * 
	 * @return  a device input
	 * 
	 * 
	 * @see IOInput
	 */
	public abstract IOInput Input();
	
	
	@Override
	public default void onUpdate(long time)
	{
		Input().onUpdate(time);
	}
}