package waffles.utils.dev.input.handler.mouse.nodal;

import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.dev.input.handler.InputHandler;
import waffles.utils.dev.input.handler.entity.InputNodal;
import waffles.utils.dev.input.handler.mouse.MouseHandler;
import waffles.utils.sets.utilities.arboreal.Nodal;
import waffles.utils.sets.utilities.arboreal.Node;

/**
 * A {@code MouseNodal} defines an {@code InputNodal} with a {@code MouseHandler}.
 *
 * @author Waffles
 * @since Apr 14, 2026
 * @version 1.1
 *
 * 
 * @see InputNodal
 */
public interface MouseNodal extends InputNodal
{
	/**
	 * A {@code MouseNodal.Handler} propagates mouse events in a {@code MouseNodal}.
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
	public static interface Handler extends InputNodal.Handler<MouseEvent>, MouseHandler
	{
		@Override
		public abstract MouseNodal Entity();
		
		@Override
		public default boolean onScroll(MouseEvent evt)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof MouseNodal)
				{
					MouseNodal n = (MouseNodal) c;
					if(n.isVisible())
					{
						MouseHandler h = n.Handler(Tool());
						if(h.onScroll(evt))
						{
							return true;
						}						
					}
				}
			}

			return false;
		}
		
		@Override
		public default boolean onMove(MouseEvent evt)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof MouseNodal)
				{
					MouseNodal n = (MouseNodal) c;
					if(n.isVisible())
					{
						MouseHandler h = n.Handler(Tool());
						if(h.onMove(evt))
						{
							return true;
						}						
					}
				}
			}

			return false;
		}
	}
}
