package waffles.utils.dev.input.handler.nodal.keyboard;

import waffles.utils.dev.input.device.keyboard.KeyEvent;
import waffles.utils.dev.input.handler.nodal.InputNodal;
import waffles.utils.dev.input.handler.tools.KeyHandler;
import waffles.utils.geom.spaces.arboreal.NodalSpace;
import waffles.utils.lang.utilities.enums.Request;

/**
 * A {@code TreeKeys} handles keyboard input for an {@code InputNodal} space.
 *
 * @author Waffles
 * @since Apr 14, 2026
 * @version 1.1
 *
 *
 * @param <N>  a nodal type
 * @see KeyHandler
 * @see InputNodal
 */
public class TreeKeys<N extends InputNodal> implements KeyHandler
{
	private NodalSpace<N> space;
	
	/**
	 * Creates a new {@code TreeKeys}.
	 * 
	 * @param s  a nodal space
	 * 
	 * 
	 * @see NodalSpace
	 */
	public TreeKeys(NodalSpace<N> s)
	{
		space = s;
	}

	
	@Override
	public Request onType(KeyEvent evt)
	{
		N root = space.Root();
		if(root != null)
		{
			KeyHandler h = root.Handler(Tool.KEYBOARD);
			if(h != null)
			{
				return h.onType(evt);
			}
		}
		
		return Request.REJECTED;
	}
		
	@Override
	public Request onDisarm(KeyEvent evt)
	{
		N root = space.Root();
		if(root != null)
		{
			KeyHandler h = root.Handler(Tool.KEYBOARD);
			if(h != null)
			{
				return h.onDisarm(evt);
			}
		}
		
		return Request.REJECTED;
	}
	
	@Override
	public Request onHold(KeyEvent evt)
	{
		N root = space.Root();
		if(root != null)
		{
			KeyHandler h = root.Handler(Tool.KEYBOARD);
			if(h != null)
			{
				return h.onHold(evt);
			}
		}
		
		return Request.REJECTED;
	}
	
	@Override
	public Request onArm(KeyEvent evt)
	{
		N root = space.Root();
		if(root != null)
		{
			KeyHandler h = root.Handler(Tool.KEYBOARD);
			if(h != null)
			{
				return h.onArm(evt);
			}
		}
		
		return Request.REJECTED;
	}
	
	@Override
	public void onUpdate(long time)
	{
		N root = space.Root();
		if(root != null)
		{
			KeyHandler h = root.Handler(Tool.KEYBOARD);
			if(h != null)
			{
				h.onUpdate(time);
			}
		}
	}
}