package waffles.utils.dev.input.handler.nodal;

import waffles.utils.dev.input.InputEvent;
import waffles.utils.dev.input.InputDevice.Tool;
import waffles.utils.dev.input.handler.locked.InputFocuser;
import waffles.utils.dev.input.handler.locked.InputLocked;
import waffles.utils.dev.utilities.Focusable;
import waffles.utils.geom.spaces.arboreal.nodal.GeometricalNodal;
import waffles.utils.lang.utilities.enums.Request;
import waffles.utils.sets.utilities.arboreal.Nodal;
import waffles.utils.sets.utilities.arboreal.Node;

/**
 * An {@code InputNodal} is an {@code InputOwner} with a parent-child relationship.
 *
 * @author Waffles
 * @since Apr 12, 2026
 * @version 1.1
 *
 * 
 * @see GeometricalNodal
 * @see InputLocked
 */
public interface InputNodal extends InputLocked, GeometricalNodal
{
	/**
	 * An {@code InputNodal.Handler} propagates input events in an {@code InputNodal}.
	 *
	 * @author Waffles
	 * @since Apr 12, 2026
	 * @version 1.1
	 *
	 *
	 * @param <E>  an event type
	 * @see InputFocuser
	 * @see InputEvent
	 * @see InputNodal
	 * @see Focusable
	 */
	public static interface Handler<E extends InputEvent> extends InputFocuser<InputNodal, E>, Focusable.Mutable<InputNodal>
	{
		/**
		 * Returns the node of the {@code Handler}.
		 * 
		 * @return  a nodal entity
		 * 
		 * 
		 * @see InputNodal
		 */
		public abstract InputNodal Entity();
		
		/**
		 * Checks if the {@code Handler} accepts input.
		 * 
		 * @return  a focus state
		 */
		public default boolean hasFocus()
		{
			InputNodal p = Entity().Parent();
			if(p != null)
			{
				Handler<?> lck = p.Handler(Tool());
				if(lck != null)
				{
					return lck.Focus() == Entity()
						|| lck.Focus() == null;
				}
				
				return false;
			}
			
			return true;
		}
		
		
		@Override
		public default void onUpdate(long time)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof InputNodal)
				{
					InputNodal n = (InputNodal) c;
					Handler<E> h = n.Handler(Tool());
					if(h != null)
					{
						h.onUpdate(time);
					}
				}
			}
		}
				
		@Override
		public default Request onDisarm(E evt)
		{
			Request p = InputFocuser.super.onDisarm(evt);
			if(p == Request.PENDING)
			{
				Node node = Entity().Arch();
				for(Nodal c : node.Children())
				{
					if(c instanceof InputNodal)
					{
						InputNodal n = (InputNodal) c;
						Handler<E> h = n.Handler(Tool());
						if(h != null)
						{
							Request q = h.onDisarm(evt);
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
		public default Request onHold(E evt)
		{
			Request p = InputFocuser.super.onHold(evt);
			if(p == Request.PENDING)
			{
				Node node = Entity().Arch();
				for(Nodal c : node.Children())
				{
					if(c instanceof InputNodal)
					{
						InputNodal n = (InputNodal) c;
						Handler<E> h = n.Handler(Tool());
						if(h != null)
						{
							Request q = h.onHold(evt);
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
		public default Request onArm(E evt)
		{
			Request p = InputFocuser.super.onArm(evt);
			if(p == Request.PENDING)
			{
				Node node = Entity().Arch();
				for(Nodal c : node.Children())
				{
					if(c instanceof InputNodal)
					{
						InputNodal n = (InputNodal) c;
						Handler<E> h = n.Handler(Tool());
						if(h != null)
						{
							Request q = h.onArm(evt);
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
	}

	
	/**
	 * Unfocuses a {@code Tool} from the {@code InputNodal}.
	 * 
	 * @param tool  an input tool
	 * 
	 * 
	 * @see Tool
	 */
	public default void unfocus(Tool tool)
	{
		InputNodal pnt = Parent();
		if(pnt != null)
		{
			Handler<?> lck = pnt.Handler(tool);
			if(lck != null)
			{
				if(lck.Focus() == this)
				{
					lck.setFocus(null);
					pnt.unfocus(tool);					
				}
			}
		}
	}
	
	/**
	 * Focuses a {@code Tool} onto the {@code InputNodal}.
	 * 
	 * @param tool  an input tool
	 * 
	 * 
	 * @see Tool
	 */
	public default void focus(Tool tool)
	{
		InputNodal pnt = Parent();
		if(pnt != null)
		{
			Handler<?> lck = pnt.Handler(tool);
			if(lck != null)
			{
				if(lck.Focus() == null)
				{
					lck.setFocus(this);
					pnt.focus(tool);
				}
			}
		}
	}

	@Override
	public default InputNodal Parent()
	{
		return (InputNodal) Arch().Parent();
	}
}