package waffles.utils.dev.input.handler.entity;

import waffles.utils.dev.input.InputDevice.Tool;

/**
 * An {@code InputLocked} defines an {@code InputNodal} with lock behavior.
 *
 * @author Waffles
 * @since Apr 14, 2026
 * @version 1.1
 *
 * 
 * @see InputNodal
 */
public interface InputLocked extends InputNodal
{
	/**
	 * Locks a {@code Tool} onto the {@code InputLocked}.
	 * 
	 * @param tool  an input tool
	 * 
	 * 
	 * @see Tool
	 */
	public default void lock(Tool tool)
	{
		InputLocked pnt = Parent();
		if(pnt != null)
		{
			InputLocker<?> lck = pnt.Handler(tool);
			if(lck != null)
			{
				if(lck.Lock() == null)
				{
					lck.setLock(this);
					pnt.lock(tool);					
				}
			}
		}
	}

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
		InputLocked pnt = Parent();
		if(pnt != null)
		{
			InputLocker<?> lck = pnt.Handler(tool);
			if(lck != null)
			{
				if(lck.Lock() == this)
				{
					lck.setLock(null);
					pnt.unlock(tool);					
				}
			}
		}
	}
		
	
	@Override
	public default InputLocked Parent()
	{
		return (InputLocked) InputNodal.super.Parent();
	}
}