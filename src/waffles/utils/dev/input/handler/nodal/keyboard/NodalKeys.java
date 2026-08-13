package waffles.utils.dev.input.handler.nodal.keyboard;

import java.util.EnumSet;

import waffles.utils.dev.input.device.keyboard.KeyCode;
import waffles.utils.dev.input.device.keyboard.KeyEvent;
import waffles.utils.dev.input.handler.locked.keyboard.KeyFocuser;
import waffles.utils.dev.input.handler.nodal.InputNodal;
import waffles.utils.dev.utilities.Focusable;
import waffles.utils.lang.utilities.enums.Request;
import waffles.utils.sets.utilities.arboreal.Nodal;
import waffles.utils.sets.utilities.arboreal.Node;

/**
 * A {@code NodalKeys} propagates key events in an {@code InputNodal}.
 *
 * @author Waffles
 * @since Jul 11, 2026
 * @version 1.1
 *
 * 
 * @see InputNodal
 * @see KeyFocuser
 * @see KeyEvent
 */
public interface NodalKeys extends InputNodal.Handler<KeyEvent>, KeyFocuser<InputNodal>
{
	/**
	 * A {@code NodalKeys.Base} implements a basic {@code NodalKeys}.
	 *
	 * @author Waffles
	 * @since Jul 11, 2026
	 * @version 1.1
	 *
	 * 
	 * @see NodalKeys
	 * @see InputNodal
	 * @see Focusable
	 */
	public static class Base extends Focusable.Base<InputNodal> implements NodalKeys
	{
		private InputNodal nodal;
		private EnumSet<KeyCode> held;
		
		/**
		 * Creates a new {@code NodalKeys}.
		 * 
		 * @param n  an input nodal
		 * 
		 * 
		 * @see InputNodal
		 */
		public Base(InputNodal n)
		{
			held = EnumSet.noneOf(KeyCode.class);
			nodal = n;
		}
		
		
		@Override
		public boolean isArmed(KeyCode c)
		{
			return held.contains(c);
		}
		
		@Override
		public Request onDisarm(KeyEvent e)
		{
			Request p = NodalKeys.super.onDisarm(e);
			held.remove(e.KeyCode());
			return p;
		}
		
		@Override
		public Request onArm(KeyEvent e)
		{
			Request p = NodalKeys.super.onArm(e);
			held.add(e.KeyCode());
			return p;
		}

		@Override
		public InputNodal Entity()
		{
			return nodal;
		}
	}
	
	
	@Override
	public default Request onType(KeyEvent evt)
	{
		Request p = KeyFocuser.super.onType(evt);
		if(p == Request.PENDING)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof InputNodal)
				{
					InputNodal n = (InputNodal) c;
					NodalKeys h = n.Handler(Tool());
					if(h != null)
					{
						Request q = h.onType(evt);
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
		return Tool.KEYBOARD;
	}
}