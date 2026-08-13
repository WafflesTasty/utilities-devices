package waffles.utils.dev.utilities;

import waffles.utils.alg.lin.measure.vector.fixed.Vector2;

/**
 * A {@code VideoMode} is a {@code GFXWindow} display mode.
 *
 * @author Waffles
 * @since Dec 19, 2015
 * @version 1.1
 */
public class VideoMode
{
	private Vector2 size;
	private int depth, refresh;
	private boolean isFullScreen;

	/**
	 * Changes the {@code VideoMode} screen mode.
	 * 
	 * @param mode  a screen mode
	 */
	public void setFullScreen(boolean mode)
	{
		isFullScreen = mode;
	}
	
	/**
	 * Changes the {@code VideoMode} refresh rate.
	 * 
	 * @param rate  a refresh rate
	 */
	public void setRefreshRate(int rate)
	{
		refresh = rate;
	}
	
	/**
	 * Changes the {@code VideoMode} window size.
	 * 
	 * @param w  a window width
	 * @param h  a window height
	 */
	public void setSize(int w, int h)
	{
		setSize(new Vector2(w, h));
	}
	
	/**
	 * Changes the {@code VideoMode} window size.
	 * 
	 * @param size  a window size
	 * 
	 * 
	 * @see Vector2
	 */
	public void setSize(Vector2 size)
	{
		this.size = size;
	}
	
	/**
	 * Changes the {@code VideoMode} bit depth.
	 * 
	 * @param depth  a bit depth
	 */
	public void setBitDepth(int depth)
	{
		this.depth = depth;
	}
		
		
	/**
	 * Returns the {@code VideoMode} screen mode.
	 * 
	 * @return  a screen mode
	 */
	public boolean isFullScreen()
	{
		return isFullScreen;
	}
		
	/**
	 * Returns the {@code VideoMode} refresh rate.
	 * 
	 * @return  a refresh rate
	 */
	public int RefreshRate()
	{
		return refresh;
	}

	/**
	 * Returns the {@code VideoMode} bit depth.
	 * 
	 * @return  a bit depth
	 */
	public int BitDepth()
	{
		return depth;
	}
	
	/**
	 * Returns the {@code VideoMode} height.
	 * 
	 * @return  a window height
	 */
	public int Height()
	{
		return (int) size.Y();
	}
	
	/**
	 * Returns the {@code VideoMode} width.
	 * 
	 * @return  a window width
	 */
	public int Width()
	{
		return (int) size.X();
	}
}