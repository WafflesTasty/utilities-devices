package waffles.utils.dev.graphics;

import waffles.utils.dev.IODevice;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.sys.utilities.VideoMode;
import waffles.utils.sys.video.graphics.GFXGraphics;
import waffles.utils.tools.patterns.basic.Disposable;

/**
 * A {@code GFXWindow} defines a rendering window in an {@link IODevice}.
 * 
 * @author Waffles
 * @since Sep 12, 2016
 * @version 1.0
 * 
 * 
 * @see GFXTarget2D
 * @see Disposable
 */
public interface GFXWindow extends Disposable, GFXTarget2D
{	
	/**
	 * Returns the graphics of the {@code GFXWindow}.
	 * 
	 * @return  a graphics object
	 * 
	 * 
	 * @see GFXGraphics
	 */
	public abstract GFXGraphics Graphics();

	/**
	 * Returns a video mode of the {@code GFXWindow}.
	 * 
	 * @return  a video mode
	 * 
	 * 
	 * @see VideoMode
	 */
	public abstract VideoMode VideoMode();
	

	@Override
	public default Arrow Scale()
	{
		int h = VideoMode().Height();
		int w = VideoMode().Width();
		
		return new Arrow(w, h);
	}
}