package waffles.utils.dev.memory.loader;

import waffles.utils.alg.lin.measure.matrix.Matrices;
import waffles.utils.alg.lin.measure.matrix.fixed.Matrix4x4;
import waffles.utils.dev.gfx.assets.frames.GFXFrame;

/**
 * A {@code WindowLoader} loads window data for a {@code GFXMemory}.
 *
 * @author Waffles
 * @since 14 Mar 2025
 * @version 1.1
 */
public interface WindowLoader
{		
	/**
	 * Creates a new {@code GFXFrame}.
	 * 
	 * @return  a frame
	 * 
	 * 
	 * @see GFXFrame
	 */
	public abstract GFXFrame createFrame();
	
	/**
	 * Creates a new NDC {@code Matrix}.
	 * 
	 * @return  an ndc matrix
	 * 
	 * 
	 * @see Matrix4x4
	 */
	public default Matrix4x4 NDCMatrix()
	{
		return Matrices.identity(4);
	}
}