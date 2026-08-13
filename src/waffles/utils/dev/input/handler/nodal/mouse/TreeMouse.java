package waffles.utils.dev.input.handler.nodal.mouse;

import waffles.utils.alg.utilities.affine.Affine;
import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.dev.input.handler.nodal.InputNodal;
import waffles.utils.dev.input.handler.tools.MouseHandler;
import waffles.utils.dev.utilities.views.Viewport;
import waffles.utils.lang.utilities.enums.Request;
import waffles.utils.dev.utilities.views.ViewSpace;

/**
 * A {@code TreeMouse} handles mouse input for an {@code InputNodal} space.
 *
 * @author Waffles
 * @since Apr 14, 2026
 * @version 1.1
 *
 *
 * @param <N>  a nodal type
 * @see MouseHandler
 * @see InputNodal
 */
public class TreeMouse<N extends InputNodal> implements MouseHandler
{
	private ViewSpace<N> tree;
	
	/**
	 * Creates a new {@code TreeMouse}.
	 * 
	 * @param t  a nodal tree
	 * 
	 * 
	 * @see ViewSpace
	 */
	public TreeMouse(ViewSpace<N> t)
	{
		tree = t;
	}

	
	@Override
	public Request onMove(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			Viewport port = tree.Viewport();
			
			if(h != null)
			{
				Affine a = port.map(e);
				if(a instanceof MouseEvent)
				{
					return h.onMove((MouseEvent) a);
				}
			}
		}
		
		return Request.REJECTED;
	}
	
	@Override
	public Request onScroll(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			Viewport port = tree.Viewport();
			
			if(h != null)
			{
				Affine a = port.map(e);
				if(a instanceof MouseEvent)
				{
					return h.onScroll((MouseEvent) a);
				}
			}
		}
		
		return Request.REJECTED;
	}
		
	@Override
	public Request onDisarm(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			Viewport port = tree.Viewport();
			
			if(h != null)
			{
				Affine a = port.map(e);				
				if(a instanceof MouseEvent)
				{
					return h.onDisarm((MouseEvent) a);
				}
			}
		}
		
		return Request.REJECTED;
	}
	
	@Override
	public Request onHold(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			Viewport port = tree.Viewport();
			
			if(h != null)
			{
				Affine a = port.map(e);
				if(a instanceof MouseEvent)
				{
					return h.onHold((MouseEvent) a);
				}
			}
		}
		
		return Request.REJECTED;
	}
	
	@Override
	public Request onArm(MouseEvent e)
	{
		N root = tree.Root();
		if(root != null)
		{
			MouseHandler h = root.Handler(Tool.MOUSE);
			Viewport port = tree.Viewport();
			
			if(h != null)
			{
				Affine a = port.map(e);				
				if(a instanceof MouseEvent)
				{
					return h.onArm((MouseEvent) a);
				}
			}
		}
		
		return Request.REJECTED;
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