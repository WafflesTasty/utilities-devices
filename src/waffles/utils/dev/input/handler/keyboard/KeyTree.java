package waffles.utils.dev.input.handler.keyboard;

import waffles.utils.dev.input.device.keyboard.KeyEvent;
import waffles.utils.dev.input.handler.keyboard.nodal.KeyNodal;
import waffles.utils.geom.spaces.trees.SpatialBoreal;

/**
 * A {@code KeyTree} handles keyboard input for a {@code KeyNodal} tree.
 *
 * @author Waffles
 * @since Apr 14, 2026
 * @version 1.1
 *
 *
 * @param <N>  a nodal type
 * @see KeyHandler
 * @see KeyNodal
 */
public class KeyTree<N extends KeyNodal> implements KeyHandler
{
	private SpatialBoreal<N> tree;
	
	/**
	 * Creates a new {@code KeyTree}.
	 * 
	 * @param t  a nodal tree
	 * 
	 * 
	 * @see SpatialBoreal
	 */
	public KeyTree(SpatialBoreal<N> t)
	{
		tree = t;
	}

	
	@Override
	public boolean onType(KeyEvent evt)
	{
		N root = tree.Root();
		if(root != null)
		{
			KeyHandler h = root.Handler(Tool.KEYBOARD);
			if(h != null)
			{
				return h.onType(evt);
			}
		}
		
		return false;
	}
		
	@Override
	public boolean onDisarm(KeyEvent evt)
	{
		N root = tree.Root();
		if(root != null)
		{
			KeyHandler h = root.Handler(Tool.KEYBOARD);
			if(h != null)
			{
				return h.onDisarm(evt);
			}
		}
		
		return false;
	}
	
	@Override
	public boolean onHold(KeyEvent evt)
	{
		N root = tree.Root();
		if(root != null)
		{
			KeyHandler h = root.Handler(Tool.KEYBOARD);
			if(h != null)
			{
				return h.onHold(evt);
			}
		}
		
		return false;
	}
	
	@Override
	public boolean onArm(KeyEvent evt)
	{
		N root = tree.Root();
		if(root != null)
		{
			KeyHandler h = root.Handler(Tool.KEYBOARD);
			if(h != null)
			{
				return h.onArm(evt);
			}
		}
		
		return false;
	}
	
	@Override
	public void onUpdate(long time)
	{
		N root = tree.Root();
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