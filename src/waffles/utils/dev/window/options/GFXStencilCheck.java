package waffles.utils.dev.window.options;

import waffles.utils.lang.utilities.enums.Equation;
import waffles.utils.tools.patterns.basic.Clearable;
import waffles.utils.tools.patterns.basic.Resettable;

/**
 * A {@code GFXStencilCheck} provides stencil check options for {@code GFXGraphics}.
 * A stencil check allows pixels to be discarded based on a binary value.
 * Each pixel is compared against a reference value, and then
 * masked together with this reference.
 * 
 * @author Waffles
 * @since Aug 13, 2026
 * @version 1.1
 *
 * 
 * @see Resettable
 * @see Clearable
 */
public interface GFXStencilCheck extends Clearable, Resettable
{
	/**
	 * A {@code Method} defines a stencil method.
	 * 
	 * @author Waffles
	 * @since Sep 12, 2016
	 * @version 1.1
	 */
	public static enum Method
	{
		/**
		 * Keep the stencil value.
		 */
		KEEP,
		/**
		 * Nullify the stencil value.
		 */
		ZERO,
		/**
		 * Replace the stencil value.
		 */
		REPLACE,
		/**
		 * Increase the stencil value.
		 */
		INCREASE,
		/**
		 * Decrease the stencil value.
		 */
		DECREASE,
		/**
		 * Increase & wrap the stencil value.
		 */
		INC_WRAP,
		/**
		 * Decrease & wrap the stencil value.
		 */
		DEC_WRAP,
		/**
		 * Bitwise invert the stencil value.
		 */
		INVERT;
	}
	
	
	/**
	 * Changes the {@code GFXStencilCheck} default.
	 * 
	 * @param v  a default value
	 */
	public abstract void setDefault(int v);
	
	/**
	 * Changes the {@code GFXStencilCheck} read state.
	 * 
	 * @param e  a depth read state
	 */
	public abstract void setEnabled(boolean e);
	
	/**
	 * Changes the {@code GFXStencilCheck} bit mask.
	 * 
	 * @param b  a back mask
	 * @param f  a front mask
	 */
	public abstract void setMask(int b, int f);

	
	/**
	 * Changes the {@code GFXStencilCheck} method.
	 * Three methods should be supplied in order.
	 * <ul>
	 * <li>An action to take when the stencil fails.</li>
	 * <li>An action to take when the stencil passes & depth fails.</li>
	 * <li>An action to take when the stencil & depth both pass.</li>
	 * </ul>
	 * 
	 * @param m  a back method
	 * 
	 * 
	 * @see Method
	 */
	public abstract void setBackMethod(Method... m);

	/**
	 * Changes the {@code GFXStencilCheck} method.
	 * Three methods should be supplied in order.
	 * <ul>
	 * <li>An action to take when the stencil fails.</li>
	 * <li>An action to take when the stencil passes & depth fails.</li>
	 * <li>An action to take when the stencil & depth both pass.</li>
	 * </ul>
	 * 
	 * @param m  a front method
	 * 
	 * 
	 * @see Method
	 */
	public abstract void setFrontMethod(Method... m);

	
	/**
	 * Changes the {@code GFXStencilCheck} equation.
	 * 
	 * @param e  an equation
	 * @param r  a reference value
	 * @param m  a bitmask value
	 * 
	 * 
	 * @see Equation
	 */
	public abstract void setBackEquation(Equation e, int r, int m);

	/**
	 * Changes the {@code GFXStencilCheck} equation.
	 * 
	 * @param e  an equation
	 * @param r  a reference value
	 * @param m  a bitmask value
	 * 
	 * 
	 * @see Equation
	 */
	public abstract void setFrontEquation(Equation e, int r, int m);

	
	/**
	 * Changes the {@code GFXStencilCheck} equation.
	 * 
	 * @param e  an equation
	 * @param r  a reference value
	 * @param m  a bitmask value
	 * 
	 * 
	 * @see Equation
	 */
	public default void setEquation(Equation e, int r, int m)
	{
		setFrontEquation(e, r, m);
		setBackEquation(e, r, m);
	}

	/**
	 * Changes the {@code GFXStencilCheck} method.
	 * Three methods should be supplied in order.
	 * <ul>
	 * <li>An action to take when the stencil fails.</li>
	 * <li>An action to take when the stencil passes & depth fails.</li>
	 * <li>An action to take when the stencil & depth both pass.</li>
	 * </ul>
	 * 
	 * @param m  a stencil method
	 * 
	 * 
	 * @see Method
	 */
	public default void setMethod(Method... m)
	{
		setFrontMethod(m);
		setBackMethod(m);
	}
	
	/**
	 * Changes the {@code GFXStencilCheck} mask.
	 * 
	 * @param m  a bit mask
	 */
	public default void setMask(int m)
	{
		setMask(m, m);
	}
}