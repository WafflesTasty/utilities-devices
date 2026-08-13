package waffles.utils.dev.input.handler.nodal.mouse;

import java.util.EnumSet;

import waffles.utils.dev.input.device.mouse.MouseButton;
import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.dev.input.device.mouse.MouseState;
import waffles.utils.dev.input.handler.InputHandler;
import waffles.utils.dev.input.handler.locked.mouse.MouseFocuser;
import waffles.utils.dev.input.handler.nodal.InputNodal;
import waffles.utils.dev.input.handler.tools.MouseHandler;
import waffles.utils.dev.utilities.Focusable;
import waffles.utils.geom.shapes.collision.Collision.Response;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.lang.utilities.enums.Request;
import waffles.utils.sets.utilities.arboreal.Nodal;
import waffles.utils.sets.utilities.arboreal.Node;

/**
 * A {@code NodalMouse} propagates mouse events in an {@code InputNodal}.
 *
 * @author Waffles
 * @since Apr 12, 2026
 * @version 1.1
 *
 *
 * @see InputHandler
 * @see MouseHandler
 * @see MouseEvent
 */
public interface NodalMouse extends InputNodal.Handler<MouseEvent>, MouseFocuser<InputNodal>
{
	/**
	 * A {@code NodalMouse.Base} implements a basic {@code NodalMouse}.
	 *
	 * @author Waffles
	 * @since Jul 11, 2026
	 * @version 1.1
	 *
	 * 
	 * @see NodalMouse
	 * @see InputNodal
	 * @see Focusable
	 */
	public static class Base extends Focusable.Base<InputNodal> implements NodalMouse
	{
		private InputNodal nodal;
		private EnumSet<MouseButton> held;
		private Response rspCursor;
		
		/**
		 * Creates a new {@code NodalMouse}.
		 * 
		 * @param n  an input nodal
		 * 
		 * 
		 * @see InputNodal
		 */
		public Base(InputNodal n)
		{
			held = EnumSet.noneOf(MouseButton.class);
			nodal = n;
		}

		
		@Override
		public boolean isArmed(MouseButton b)
		{
			return held.contains(b);
		}
		
		@Override
		public Request onDisarm(MouseEvent e)
		{
			Request p = NodalMouse.super.onDisarm(e);
			held.remove(e.Button());
			return p;
		}
		
		@Override
		public Request onMove(MouseEvent e)
		{
			Request p = NodalMouse.super.onMove(e);
			if(p == Request.PENDING)
			{
				Point o = e.Origin();
				InputNodal n = Entity();
				rspCursor = n.contain(o);
			}
			
			return p;
		}
		
		@Override
		public Request onArm(MouseEvent e)
		{
			Request p = NodalMouse.super.onArm(e);
			if(Entity().contains(e.Origin()))
			{
				held.add(e.Button());
			}

			return p;
		}

		@Override
		public InputNodal Entity()
		{
			return nodal;
		}
		
		@Override
		public boolean hasCursor()
		{
			if(rspCursor != null)
			{
				return rspCursor.hasImpact();
			}
			
			return false;
		}
	}


	/**
	 * Checks the cursor in the {@code NodalMouse}.
	 * 
	 * @return  {@code true} if cursor is present.
	 */
	public abstract boolean hasCursor();
	
	/**
	 * Returns the state of a {@code MouseButton}.
	 * 
	 * @param b  a mouse button
	 * @return   a button state
	 * 
	 * 
	 * @see MouseButton
	 * @see MouseState
	 */
	public default MouseState stateOf(MouseButton b)
	{
		if(isArmed(b))
		{
			if(hasCursor())
				return MouseState.ACTIVATABLE;
			return MouseState.DISARMABLE;
		}
		
		if(hasCursor())
			return MouseState.ARMABLE;
		return MouseState.IDLE;
	}
	
	
	@Override
	public default Request onScroll(MouseEvent evt)
	{
		Request p = MouseFocuser.super.onScroll(evt);
		if(p == Request.PENDING)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof InputNodal)
				{
					InputNodal n = (InputNodal) c;
					NodalMouse h = n.Handler(Tool());
					if(h != null)
					{
						Request q = h.onScroll(evt);
						if(q == Request.ACCEPTED)
						{
							return q;
						}				
					}
				}
			}
		}
		
		return p;
	}
	
	@Override
	public default Request onMove(MouseEvent evt)
	{
		Request p = MouseFocuser.super.onMove(evt);
		if(p == Request.PENDING)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof InputNodal)
				{
					InputNodal n = (InputNodal) c;
					NodalMouse h = n.Handler(Tool());
					if(h != null)
					{
						Request q = h.onMove(evt);
						if(q == Request.ACCEPTED)
						{
							return q;
						}				
					}
				}
			}
		}
		
		return p;
	}
	
	@Override
	public default Tool Tool()
	{
		return Tool.MOUSE;
	}
}
