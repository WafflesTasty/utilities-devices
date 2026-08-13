package waffles.utils.dev.window.options;

import waffles.utils.dacs.utilities.color.Color;
import waffles.utils.tools.patterns.basic.Resettable;

/**
 * A {@code GFXBlender} provides blending options for {@code GFXGraphics}.
 * When enabled, source and destination colors are blended through an equation
 * of the form \u03b1 * Cs \u2299 Cd * \u03b2. The {@code Method} supplied to the
 * {@code GFXBlender} determines the definition of \u2299 while \u03b1, \u03b2
 * represent the {@code Factor} of resp. the source and the target pixel.
 * 
 * @author Waffles
 * @since Sep 12, 2016
 * @version 1.1
 * 
 * 
 * @see Resettable
 */
public interface GFXBlender extends Resettable
{
	/**
	 * A {@code Factor} defines a blending factor.
	 * 
	 * @author Waffles
	 * @since Sep 12, 2016
	 * @version 1.0
	 */
	public static enum Factor
	{
		/**
		 * The factor (i, i, i, 1.0) where i = min(Cs.a, 1.0 - Ct.a).
		 */
		SRC_ALPHA_SATURATE,
		
		/**
		 * The factor 1.0 - Cb.rgb where Cb is a blender constant.
		 */
		ONE_MINUS_CONSTANT_COLOR,
		/**
		 * The factor 1.0 - Cb.a where Cb is a blender constant.
		 */
		ONE_MINUS_CONSTANT_ALPHA,
		/**
		 * The factor Cb.rgb where Cb is a blender constant.
		 */
		CONSTANT_COLOR,
		/**
		 * The factor Cb.a where Cb is a blender constant.
		 */
		CONSTANT_ALPHA,
		
		/**
		 * The factor 1.0 - Cr.rgb where Cr is a second source.
		 */
		ONE_MINUS_SRC1_COLOR,
		/**
		 * The factor 1.0 - Cr.a where Cr is a second source.
		 */
		ONE_MINUS_SRC1_ALPHA,
		/**
		 * The factor Cr.rgb where Cr is a second source.
		 */
		SRC1_COLOR,
		/**
		 * The factor Cr.a where Cr is a second source.
		 */
		SRC1_ALPHA,
		
		/**
		 * The factor 1.0 - Cd.a.
		 */
		ONE_MINUS_DST_ALPHA,
		/**
		 * The factor 1.0 - Cd.rgb.
		 */
		ONE_MINUS_DST_COLOR,
		/**
		 * The factor 1.0 - Cs.rgb.
		 */
		ONE_MINUS_SRC_COLOR,
		/**
		 * The factor 1.0 - Cs.a.
		 */
		ONE_MINUS_SRC_ALPHA,
		
		/**
		 * The factor Cd.a.
		 */
		DST_ALPHA,
		/**
		 * The factor Cd.rgb.
		 */
		DST_COLOR,
		/**
		 * The factor Cs.a.
		 */
		SRC_ALPHA,
		/**
		 * The factor Cs.rgb.
		 */
		SRC_COLOR,
		
		/**
		 * The factor 0.0.
		 */
		ZERO,
		/**
		 * The factor 1.0.
		 */
		ONE;
	}
	
	/**
	 * A {@code Method} defines a blending method.
	 * 
	 * @author Waffles
	 * @since Sep 12, 2016
	 * @version 1.0
	 */
	public static enum Method
	{
		/**
		 * The method Ct * \u03b2 - Cs * \u03b1.
		 */
		REVERSE_SUBTRACT,
		/**
		 * The method \u03b1 * Cs - Ct * \u03b2.
		 */
		SUBTRACT,
		/**
		 * The method \u03b1 * Cs + Ct * \u03b2.
		 */
		ADD,
		/**
		 * The method min(\u03b1 * Cs, Ct * \u03b2).
		 */
		MIN,
		/**
		 * The method max(\u03b1 * Cs, Ct * \u03b2).
		 */
		MAX;
	}

	
	/**
	 * Changes the {@code GFXColorBlend} constant.
	 * 
	 * @param c  a color constant
	 * 
	 * 
	 * @see Color
	 */
	public abstract void setConstant(Color c);
	
	/**
	 * Changes the {@code GFXBlender} state.
	 * 
	 * @param e  a blender state
	 */
	public abstract void setEnabled(boolean e);
	
	
	/**
	 * Changes the {@code GFXBlender} alpha method.
	 * 
	 * @param m  a blend method
	 * 
	 * 
	 * @see Method
	 */
	public abstract void setAlphaMethod(Method m);
	
	/**
	 * Changes the {@code GFXBlender} color method.
	 * 
	 * @param m  a blend method
	 * 
	 * 
	 * @see Method
	 */
	public abstract void setColorMethod(Method m);
	
	
	/**
	 * Changes the {@code GFXBlender} alpha factor.
	 * 
	 * @param s  a source factor
	 * @param d  a destination factor
	 * 
	 * 
	 * @see Factor
	 */
	public abstract void setAlphaFactor(Factor s, Factor d);

	/**
	 * Changes the {@code GFXBlender} color factor.
	 * 
	 * @param s  a source factor
	 * @param d  a destination factor
	 * 
	 * 
	 * @see Factor
	 */
	public abstract void setColorFactor(Factor s, Factor d);
	
	
	/**
	 * Changes the {@code GFXBlender} factor.
	 * 
	 * @param s  a source factor
	 * @param d  a destination factor
	 * 
	 * 
	 * @see Factor
	 */
	public default void setFactor(Factor s, Factor d)
	{
		setAlphaFactor(s, d);
		setColorFactor(s, d);
	}
	
	/**
	 * Changes the {@code GFXBlender} method.
	 * 
	 * @param m  a blend method
	 * 
	 * 
	 * @see Method
	 */
	public default void setMethod(Method m)
	{
		setAlphaMethod(m);
		setColorMethod(m);
	}

	/**
	 * Enables default blending.
	 */
	public default void standard()
	{		
		setColorFactor(Factor.SRC_ALPHA, Factor.ONE_MINUS_SRC_ALPHA);
		setAlphaFactor(Factor.ONE, Factor.ONE);
		setColorMethod(Method.ADD);
		setAlphaMethod(Method.MAX);
		setEnabled(true);
	}
}
