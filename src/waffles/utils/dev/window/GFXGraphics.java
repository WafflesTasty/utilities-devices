package waffles.utils.dev.window;

import waffles.utils.dev.window.options.GFXBlender;
import waffles.utils.dev.window.options.GFXDepthCheck;
import waffles.utils.dev.window.options.GFXDrawTools;
import waffles.utils.dev.window.options.GFXFrameBuffer;
import waffles.utils.dev.window.options.GFXScissorCheck;
import waffles.utils.dev.window.options.GFXTesselator;
import waffles.utils.tools.patterns.basic.Resettable;

/**
 * A {@code GFXGraphics} provides various rendering commands for a {@code GFXWindow}.
 * Each set of commands is grouped together in a {@code GFXGraphics} component.
 * The following components are available for use.
 * <ul>
 *  <li>{@link #Draw()} defines draw commands.</li>
 *  <li>{@link #Blender()} defines blending options.</li>
 *  <li>{@link #Frames()} defines framebuffer options.</li>
 *  <li>{@link #DepthCheck()} defines depth check options.</li>
 *  <li>{@link #ScissorCheck()} defines scissor check options.</li>
 *  <li>{@link #Tesselator()} defines tesselation options.</li>
 * </ul>
 * 
 * @author Waffles
 * @since Sep 12, 2016
 * @version 1.1
 * 
 * 
 * @see Resettable
 */
public interface GFXGraphics extends Resettable
{
	/**
	 * Returns {@code GFXBlender} options.
	 * 
	 * @return  blend options
	 * 
	 * 
	 * @see GFXBlender
	 */
	public abstract GFXBlender Blender();
	
	/**
	 * Returns draw options of the {@code GFXGraphics}.
	 * 
	 * @return  a renderer
	 * 
	 * 
	 * @see GFXDrawTools
	 */
	public abstract GFXDrawTools Draw();
	

	
	/**
	 * Returns framebuffer options of the {@code GFXGraphics}.
	 * 
	 * @return  framebuffer options
	 * 
	 * 
	 * @see GFXFrameBuffer
	 */
	public abstract GFXFrameBuffer Frames();
	
	/**
	 * Returns depth check options of the {@code GFXGraphics}.
	 * 
	 * @return  depth check options
	 * 
	 * 
	 * @see GFXDepthCheck
	 */
	public abstract GFXDepthCheck DepthCheck();
			
	/**
	 * Returns scissor check options of the {@code GFXGraphics}.
	 * 
	 * @return  scissor check options
	 * 
	 * 
	 * @see GFXScissorCheck
	 */
	public abstract GFXScissorCheck ScissorCheck();

	/**
	 * Returns tesselation options of the {@code GFXGraphics}.
	 * 
	 * @return  tesselation options
	 * 
	 * 
	 * @see GFXTesselator
	 */
	public abstract GFXTesselator Tesselator();


	@Override
	public default void reset()
	{
		Draw().reset();
		Blender().reset();
		DepthCheck().reset();
		ScissorCheck().reset();
		Tesselator().reset();
	}
}