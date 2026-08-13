package waffles.utils.dev.window.options;

import waffles.utils.geom.shapes.convex.axial.cube.base.Rectangle;
import waffles.utils.tools.patterns.basic.Resettable;

/**
 * A {@code GFXScissorCheck} provides scissor check options for {@code GFXGraphics}.
 * A scissor check allows fragments to be discarded outside its bounds.
 * 
 * @author Waffles
 * @since Sep 12, 2016
 * @version 1.1
 * 
 * 
 * @see Resettable
 */
public interface GFXScissorCheck extends Resettable
{
	/**
	 * Changes the {@code GFXScissorCheck} state.
	 * 
	 * @param e  a scissor state
	 */
	public abstract void setEnabled(boolean e);
	
	/**
	 * Changes the {@code GFXScissorCheck} bounds.
	 * 
	 * @param x  an x-coordinate
	 * @param y  an y-coordinate
	 * @param w  a bounds width
	 * @param h  a bounds height
	 */
	public abstract void setBounds(int x, int y, int w, int h);
	
	/**
	 * Changes the {@code GFXScissorCheck} bounds.
	 * 
	 * @param r  scissor bounds
	 * 
	 * 
	 * @see Rectangle
	 */
	public default void setBounds(Rectangle r)
	{
		if(r == null)
			setBounds(0, 0, 0, 0);
		else
		{
			int x = (int) (r.Bounds().XMin() - 0.5f);
			int y = (int) (r.Bounds().YMin() - 0.5f);
			int w = (int) (r.Width()  + 0.5f);
			int h = (int) (r.Height() + 0.5f);
			
			setBounds(x, y, w, h);
		}
	}
}