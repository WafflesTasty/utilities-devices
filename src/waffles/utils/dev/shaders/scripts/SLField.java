package waffles.utils.dev.shaders.scripts;

import waffles.utils.dev.memory.GFXField;
import waffles.utils.dev.shaders.scripts.vars.SLVariable;
import waffles.utils.tools.patterns.properties.counters.Discernible;

/**
 * An {@code SLField} defines an {@code SLVariable} as a shader field.
 *
 * @author Waffles
 * @since May 29, 2026
 * @version 1.1
 *
 * 
 * @see Discernible
 * @see SLVariable
 */
public interface SLField extends Discernible, SLVariable
{
	/**
	 * An {@code SLField.Base} implements a basic {@code SLField}.
	 *
	 * @author Waffles
	 * @since May 29, 2026
	 * @version 1.1
	 *
	 * 
	 * @see SLVariable
	 * @see SLField
	 */
	public static class Base extends SLVariable.Base implements SLField
	{
		private boolean perPatch;
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(SLType t, int d, String l)
		{
			this(t, 1, d, l);
		}
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param c  a data count
		 * @param d  a data dimension
		 * @param l  a data label
		 */
		public Base(SLType t, int c, int d, String l)
		{
			super(t, c, d, l);
		}
		
		/**
		 * Creates a new {@code Base}.
		 * 
		 * @param t  a data type
		 * @param l  a data label
		 * @param d  a data source
		 * 
		 * 
		 * @see GFXField
		 */
		public Base(SLType t, String l, GFXField<?> d)
		{
			super(t, l, d);
		}

		/**
		 * Changes the {@code SLField} patch mode.
		 * 
		 * @param p  a patch mode
		 */
		public void setPatchMode(boolean p)
		{
			perPatch = p;
		}
		
				
		@Override
		public boolean isPerPatch()
		{
			return perPatch;
		}

		@Override
		public GFXField<?> Field()
		{
			return (GFXField<?>) super.Field();
		}
	}
	
	
	/**
	 * Returns the patch mode of the {@code SLField}.
	 * 
	 * @return  a patch mode
	 */
	public abstract boolean isPerPatch();
	
	
	@Override
	public abstract GFXField<?> Field();
	
	@Override
	public default int ID()
	{
		return Field().ID();
	}
}