package waffles.utils.dev.window;

import waffles.utils.dacs.File;
import waffles.utils.dacs.utilities.color.Colored;
import waffles.utils.dev.IODevice;
import waffles.utils.dev.gfx.GFXTarget2D;
import waffles.utils.dev.utilities.Drawable;
import waffles.utils.dev.utilities.VideoMode;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.lang.utilities.patterns.Labelled;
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
 * @see Drawable
 * @see Labelled
 * @see Colored
 */
public interface GFXWindow extends Disposable, Drawable, Colored, Labelled, GFXTarget2D
{	
	/**
	 * A {@code Settings} defines settings for a {@code GFXWindow}.
	 *
	 * @author Waffles
	 * @since 17 Jul 2020
	 * @version 1.0
	 * 
	 * 
	 * @see Labelled
	 * @see Colored
	 */
	public static interface Settings extends Colored.Mutable, Labelled.Mutable
	{
		/**
		 * Returns a {@code GFXWindow} ratio.
		 * 
		 * @return  a window ratio
		 */
		public default float Ratio()
		{
			return (float) Mode().Width()
				 / (float) Mode().Height();
		}

		/**
		 * Changes the {@code GFXWindow} icon.
		 * 
		 * @param icon  a window icon
		 * 
		 * 
		 * @see File
		 */
		public abstract void setIcon(File icon);
		
		/**
		 * Changes the {@code GFXWindow} video mode.
		 * 
		 * @param m  a video mode
		 * 
		 * 
		 * @see VideoMode
		 */
		public abstract void setMode(VideoMode m);

		/**
		 * Returns the {@code GFXWindow} video mode.
		 * 
		 * @return  a video mode
		 * 
		 * 
		 * @see VideoMode
		 */
		public abstract VideoMode Mode();
		
		/**
		 * Returns the {@code GFXWindow} icon.
		 * 
		 * @return  a window icon
		 * 
		 * 
		 * @see File
		 */
		public abstract File Icon();
	}

	
	/**
	 * Returns a video mode of the {@code GFXWindow}.
	 * 
	 * @return  a video mode
	 * 
	 * 
	 * @see VideoMode
	 */
	public abstract VideoMode Mode();
	
	/**
	 * Returns the graphics of the {@code GFXWindow}.
	 * 
	 * @return  a graphics object
	 * 
	 * 
	 * @see GFXGraphics
	 */
	public abstract GFXGraphics Graphics();

	
	@Override
	public default Arrow Scale()
	{
		int w = Mode().Width();
		int h = Mode().Height();
		return new Arrow(w, h);
	}
}