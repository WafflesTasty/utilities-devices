package waffles.utils.dev.graphics.programs.shaders.global;

import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.shaders.scripts.funcs.Mixer;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLCouple;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Input;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Output;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLFloat;

/**
 * A {@code GBLCoupleMixer} defines a couple shader with mixed data.
 *
 * @author Waffles
 * @since Jan 6, 2024
 * @version 1.1
 * 
 * 
 * @see GBLCoupleShader
 */
public interface GBLCoupleMixer extends GBLCoupleShader
{		
	/**
	 * A {@code Format} defines settings for a {@code GBLCoupleMixer}.
	 *
	 * @author Waffles
	 * @since 08 Jun 2025
	 * @version 1.1
	 * 
	 * 
	 * @see GBLCoupleShader
	 */
	public static interface Format extends GBLCoupleShader.Format
	{
		/**
		 * Returns the value mixer {@code Function}.
		 * 
		 * @param w  a mixer variable
		 * @param d  a mixer dimension
		 * @return   a mixer function
		 * 
		 * 
		 * @see SLFloat
		 * @see Mixer
		 */
		public default Mixer Mixer(SLFloat w, int d)
		{
			return new Mixer(w, d);
		}
	}

	/**
	 * Returns the mixer weight {@code Variable}.
	 * 
	 * @return  a weight variable
	 * 
	 * 
	 * @see SLFloat
	 */
	public abstract SLFloat Weight();

	
	@Override
	public abstract Format Format();

	@Override
	public default String Functions()
	{
		String src = "";
		for(int k = 1; k < 5; k++)
		{
			Mixer mix = Format().Mixer(Weight(), k);
			src += mix.define(Stage());
		}
		
		return src;
	}
	
	@Override
	public default String Body()
	{
		String src = "";
		for(SLCouple c : Format().Couples(Stage()))
		{
			src += "    ";
			if(Stage() != Stage.TES_EVAL
			|| c.isPerPatch())
			{
				src += c.connect(Stage());
				src += ";" + "\r\n";
				continue;
			}

			
			int d = c.Dimension();
			Input ipt = c.input(Stage());
			Mixer mix = Format().Mixer(Weight(), d);
			Output opt = c.output(Stage());
			
			src += opt.Label() + " = ";
			src += mix.calls(ipt);
			src += ";" + "\r\n";
		}
		
		return src;
	}
}