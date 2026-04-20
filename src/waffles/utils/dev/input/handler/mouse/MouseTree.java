package waffles.utils.dev.input.handler.mouse;

import waffles.utils.alg.utilities.affine.Affine;
import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.dev.input.handler.mouse.nodal.MouseNodal;
import waffles.utils.dev.utilities.views.Viewport;
import waffles.utils.dev.utilities.views.ViewBoreal;

/**
 * A {@code MouseTree} handles mouse input for a {@code MouseNodal} tree.
 *
 * @author Waffles
 * @since Apr 14, 2026
 * @version 1.1
 *
 *
 * @param <N>  a nodal type
 * @see MouseHandler
 * @see MouseNodal
 */
public class MouseTree<N extends MouseNodal> implements MouseHandler
{
	private ViewBoreal<N> tree;
	
	/**
	 * Creates a new {@code MouseTree}.
	 * 
	 * @param t  a nodal tree
	 * 
	 * 
	 * @see ViewBoreal
	 */
	public MouseTree(ViewBoreal<N> t)
	{
		tree = t;
	}

	
	@Override
	public boolean onMove(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			if(h != null)
			{
				Viewport port = tree.Viewport();
				Affine a = port.map(e);
				
				if(a instanceof MouseEvent)
				{
					return h.onMove((MouseEvent) a);
				}
			}
		}
		
		return false;
	}
	
	@Override
	public boolean onScroll(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			if(h != null)
			{
				Viewport port = tree.Viewport();
				Affine a = port.map(e);
				
				if(a instanceof MouseEvent)
				{
					return h.onScroll((MouseEvent) a);
				}
			}
		}
		
		return false;
	}
		
	@Override
	public boolean onDisarm(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			if(h != null)
			{
				Viewport port = tree.Viewport();
				Affine a = port.map(e);
				
				if(a instanceof MouseEvent)
				{
					return h.onDisarm((MouseEvent) a);
				}
			}
		}
		
		return false;
	}
	
	@Override
	public boolean onHold(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			if(h != null)
			{
				Viewport port = tree.Viewport();
				Affine a = port.map(e);
				
				if(a instanceof MouseEvent)
				{
					return h.onHold((MouseEvent) a);
				}
			}
		}
		
		return false;
	}
	
	@Override
	public boolean onArm(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			if(h != null)
			{
				Viewport port = tree.Viewport();
				Affine a = port.map(e);
				
				if(a instanceof MouseEvent)
				{
					return h.onArm((MouseEvent) a);
				}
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
			MouseHandler h = root.Handler(Tool.MOUSE);
			if(h != null)
			{
				h.onUpdate(time);
			}
		}
	}
}