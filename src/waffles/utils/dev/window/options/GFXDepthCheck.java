package waffles.utils.dev.window.options;

import waffles.utils.lang.utilities.enums.Equation;
import waffles.utils.tools.patterns.basic.Clearable;
import waffles.utils.tools.patterns.basic.Resettable;

/**
 * A {@code GFXDepthCheck} provides depth check options for {@code GFXGraphics}.
 * A depth check allows fragments to be discarded based on their depth value.
 * 
 * @author Waffles
 * @since Sep 12, 2016
 * @version 1.1
 * 
 * 
 * @see Resettable
 * @see Clearable
 */
public interface GFXDepthCheck extends Clearable, Resettable
{
	/**
	 * Changes the {@code GFXDepthCheck} default.
	 * 
	 * @param v  a default value
	 */
	public abstract void setDefault(float v);
	
	/**
	 * Changes the {@code GFXDepthCheck} read state.
	 * 
	 * @param e  a depth read state
	 */
	public abstract void setEnabled(boolean e);
		
	/**
	 * Changes the {@code GFXDepthCheck} write state.
	 * 
	 * @param w  a depth write state
	 */
	public abstract void setWritable(boolean w);
	
	/**
	 * Changes the {@code GFXDepthCheck} equate method.
	 * 
	 * @param e  an equation method
	 * 
	 * 
	 * @see Equation
	 */
	public abstract void setMethod(Equation e);
	
	/**
	 * Changes the {@code GFXDepthCheck} mapping.
	 * This maps unit depth [-1.0, 1.0] to a depth
	 * value within [0.0, 1.0]. Any fragment falling
	 * outside this range will be discarded.
	 * 
	 * @param n  a near value
	 * @param f  a far value
	 */
	public abstract void map(float n, float f);
}