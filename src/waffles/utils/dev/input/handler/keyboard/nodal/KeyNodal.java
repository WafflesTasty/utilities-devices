package waffles.utils.dev.input.handler.keyboard.nodal;

import waffles.utils.dev.input.device.keyboard.KeyEvent;
import waffles.utils.dev.input.handler.InputHandler;
import waffles.utils.dev.input.handler.entity.InputNodal;
import waffles.utils.dev.input.handler.keyboard.KeyHandler;
import waffles.utils.sets.utilities.arboreal.Nodal;
import waffles.utils.sets.utilities.arboreal.Node;

/**
 * A {@code KeyNodal} defines an {@code InputNodal} with a {@code KeyHandler}.
 *
 * @author Waffles
 * @since Apr 14, 2026
 * @version 1.1
 *
 * 
 * @see InputNodal
 */
public interface KeyNodal extends InputNodal
{
	/**
	 * A {@code KeyNodal.Handler} propagates key events in a {@code KeyNodal}.
	 *
	 * @author Waffles
	 * @since Apr 12, 2026
	 * @version 1.1
	 *
	 *
	 * @see InputHandler
	 * @see KeyHandler
	 * @see KeyEvent
	 */
	public static interface Handler extends InputNodal.Handler<KeyEvent>, KeyHandler
	{
		@Override
		public abstract KeyNodal Entity();
		
		@Override
		public default boolean onType(KeyEvent evt)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof KeyNodal)
				{
					KeyNodal n = (KeyNodal) c;
					if(n.isVisible())
					{
						KeyHandler h = n.Handler(Tool());
						if(h.onType(evt))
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
