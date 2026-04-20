package waffles.utils.dev.input.handler.mouse.nodal;

import waffles.utils.dev.input.device.mouse.MouseButton;
import waffles.utils.dev.input.device.mouse.MouseEvent;
import waffles.utils.geom.shapes.points.Point;

/**
 * A {@code MouseFocus} defines a {@code MouseLocker} that tracks mouse focus.
 *
 * @author Waffles
 * @since Apr 20, 2026
 * @version 1.1
 *
 * 
 * @see MouseLocker
 */
public class MouseFocus extends MouseLocker
{
	/**
	 * A {@code MouseFocus.State} defines a unique state of a {@code MouseFocus}.
	 * For any mouse button, its state depends on whether the locker has
	 * mouse focus, and whether the button is armed.
	 * 
	 * @author Waffles
	 * @since Feb 24, 2018
	 * @version 1.0
	 */
	public static enum State
	{
		/**
		 * The {@code MouseLocker} is inactive.
		 */
		IDLE,
		/**
		 * The {@code MouseLocker} has focus on the mouse.
		 */
		ARMABLE,
		/**
		 * The {@code MouseLocker} has focus and the button is armed.
		 */
		ACTIVATABLE,
		/**
		 * The {@code MouseLocker} has no focus but the button is armed.
		 */
		DISARMABLE;
	}
	
	
	private boolean hasFocus;
	
	/**
	 * Creates a new {@code MouseFocus}.
	 * 
	 * @param n  a nodal entity
	 */
	public MouseFocus(MouseNodal n)
	{
		super(n);
	}
	
	/**
	 * Returns the state of the {@code MouseFocus}.
	 * 
	 * @param b  a mouse button
	 * @return   a button state
	 * 
	 * 
	 * @see MouseButton
	 * @see State
	 */
	public State stateOf(MouseButton b)
	{
		if(isArmed(b))
		{
			if(hasFocus())
				return State.ACTIVATABLE;
			return State.DISARMABLE;
		}
		
		if(hasFocus())
			return State.ARMABLE;
		return State.IDLE;
	}
	
	/**
	 * Returns the focus of the {@code MouseFocus}.
	 * 
	 * @return  a mouse focus
	 */
	public boolean hasFocus()
	{
		return hasFocus;
	}


	@Override
	public boolean onMove(MouseEvent e)
	{
		if(super.onMove(e))
		{
			return true;
		}
		
		Point o = e.Origin();
		hasFocus = Entity().contains(o);
		return false;
	}
}