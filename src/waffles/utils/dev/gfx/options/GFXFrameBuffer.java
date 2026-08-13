package waffles.utils.dev.gfx.options;

import waffles.utils.dev.gfx.assets.frames.GFXFrame;
import waffles.utils.sets.queues.Queue;

/**
 * A {@code GFXFrameBuffer} interface defines {@code GFXFrame} options for {@code GFXGraphics}.
 *
 * @author Waffles
 * @since 22 Mar 2025
 * @version 1.1
 */
public interface GFXFrameBuffer extends Queue<GFXFrame>
{
	/**
	 * Returns the current {@code GFXFrame} set.
	 * 
	 * @return  a frame set
	 * 
	 * 
	 * @see GFXFrame
	 */
	public abstract GFXFrame[] Frames();
}