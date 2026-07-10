package waffles.utils.dev.graphics.programs;

import waffles.utils.dev.graphics.GFXSource;
import waffles.utils.sets.countable.AtomicSet;
import waffles.utils.tools.patterns.basic.Activator;
import waffles.utils.tools.patterns.basic.Loadable;

/**
 * A {@code GFXProgram} defines a {@code GFXShader} program pipeline.
 * 
 * @author Waffles
 * @since Sep 8, 2016
 * @version 1.0
 * 
 * 
 * @see GFXSource
 * @see Activator
 * @see AtomicSet
 * @see Loadable
 */
public interface GFXProgram extends GFXSource, Activator, Loadable, AtomicSet<GFXShader>
{
	/**
	 * Defines an illegal parameter index.
	 */
	public static final int X = -1;
	
	
	@Override
	public default String Source()
	{
		int idx = 1;
		String src = "";
		for(GFXShader s : this)
		{
			src += "---------" + "\r\n";
			src += "SHADER " + idx + "\r\n";
			src += "---------" + "\r\n";
			
			src += s.Source() + "\r\n\r\n";
			
			idx++;
		}

		return src;
	}
}