package waffles.utils.dev.input.handler.locked;

import waffles.utils.dev.input.InputDevice.Tool;
import waffles.utils.dev.input.handler.InputOwner;
import waffles.utils.dev.utilities.Lockable;

/**
 * An {@code InputLocked} is an {@code InputOwner} that can lock its handlers.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 * 
 * @see InputOwner
 */
public interface InputLocked extends InputOwner
{
	/**
	 * Unlocks a {@code Tool} from the {@code InputLocked}.
	 * 
	 * @param tool  an input tool
	 * 
	 * 
	 * @see Tool
	 */
	public default void unlock(Tool tool)
	{
		InputLocker<?> lck = Handler(tool);
		if(lck != null)
		{
			Lockable.Mutable m = lck.Mutator();
			if(m != null)
			{
				m.setLock(false);
			}
		}
	}
	
	/**
	 * Locks a {@code Tool} from the {@code InputLocked}.
	 * 
	 * @param tool  an input tool
	 * 
	 * 
	 * @see Tool
	 */
	public default void lock(Tool tool)
	{
		InputLocker<?> lck = Handler(tool);
		if(lck != null)
		{
			Lockable.Mutable m = lck.Mutator();
			if(m != null)
			{
				m.setLock(true);
			}
		}
	}
}