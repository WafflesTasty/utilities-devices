package waffles.utils.dev.input.handler.mouse.nodal;

import java.util.EnumSet;

import waffles.utils.dev.input.device.mouse.MouseButton;
import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.dev.input.handler.entity.InputLocker;
import waffles.utils.dev.input.handler.entity.InputNodal;
import waffles.utils.dev.input.handler.mouse.nodal.MouseNodal.Handler;
import waffles.utils.geom.shapes.points.Point;

/**
 * A {@code MouseLocker} defines an {@code InputLocker} for a {@code MouseDevice}.
 *
 * @author Waffles
 * @since Apr 14, 2026
 * @version 1.1
 *
 * 
 * @see InputLocker
 * @see MouseEvent
 * @see MouseNodal
 */
public class MouseLocker extends InputLocker<MouseEvent> implements MouseNodal.Handler
{	
	private EnumSet<MouseButton> held;
	
	/**
	 * Creates a new {@code MouseLocker}.
	 * 
	 * @param n  a nodal entity
	 * 
	 * 
	 * @see MouseNodal
	 */
	public MouseLocker(MouseNodal n)
	{
		super(n); held = EnumSet.noneOf(MouseButton.class);
	}

	
	@Override
	public boolean onArm(MouseEvent e)
	{
		if(super.onArm(e))
		{
			return true;
		}

		Point o = e.Origin();
		if(Entity().contains(o))
		{
			held.add(e.Button());			
		}

		return false;
	}
		
	@Override
	public boolean onMove(MouseEvent e)
	{
		if(Lock() != null)
		{
			InputNodal n = Lock();
			MouseLocker h = n.Handler(Tool());
			if(h != null)
			{
				return h.onMove(e);
			}
		}

		return Handler.super.onMove(e);
	}
	
	@Override
	public boolean onDisarm(MouseEvent e)
	{
		if(super.onDisarm(e))
		{
			return true;
		}

		held.remove(e.Button());
		return false;
	}
	
	@Override
	public boolean onScroll(MouseEvent e)
	{
		if(Lock() != null)
		{
			InputNodal n = Lock();
			MouseLocker h = n.Handler(Tool());
			if(h != null)
			{
				return h.onScroll(e);
			}
		}

		return Handler.super.onScroll(e);
	}
			
	@Override
	public boolean isArmed(MouseButton b)
	{
		return held.contains(b);
	}
		
	@Override
	public MouseNodal Entity()
	{
		return (MouseNodal) super.Entity();
	}
	
	@Override
	public Tool Tool()
	{
		return Tool.MOUSE;
	}
}