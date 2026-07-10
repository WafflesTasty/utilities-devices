package waffles.utils.dev.graphics.programs;

import waffles.utils.dev.graphics.GFXSource;
import waffles.utils.tools.collections.iterators.PrevIterator;
import waffles.utils.tools.patterns.basic.Loadable;

/**
 * A {@code GFXShader} defines a single shader stage in a {@code GFXProgram}.
 * 
 * @author Waffles
 * @since Sep 18, 2016
 * @version 1.0
 * 
 * 
 * @see GFXSource
 * @see Loadable
 */
public interface GFXShader extends GFXSource, Loadable
{
	/**
	 * A {@code Stage} defines a single stage in a {@code GFXProgram}.
	 * 
	 * @author Waffles
	 * @since Sep 8, 2016
	 * @version 1.0
	 * 
	 * 
	 * @see PrevIterator
	 */
	public static enum Stage implements PrevIterator<Stage>
	{
		/**
		 * A vertex input shader.
		 */
		VERTEX,
		/**
		 * A fragment output shader.
		 */
		FRAGMENT,
		/**
		 * A vertex geometry shader.
		 */
		GEOMETRY,
		/**
		 * A tesselation control shader.
		 */
		TES_CONTROL,
		/**
		 * A tesselation evaluation shader.
		 */
		TES_EVAL,
		/**
		 * A computation shader.
		 */
		COMPUTE;
		
		
		@Override
		public Stage prev()
		{
			switch(this)
			{
			case VERTEX:
				return null;
			case TES_CONTROL:
				return VERTEX;
			case TES_EVAL:
				return TES_CONTROL;
			case GEOMETRY:
				return TES_EVAL;
			case FRAGMENT:
				return GEOMETRY;
			case COMPUTE:
			default:
				return null;
			}
		}
		
		@Override
		public boolean hasNext()
		{
			switch(this)
			{
			case GEOMETRY:
			case TES_CONTROL:
			case TES_EVAL:
			case VERTEX:
				return true;
			case COMPUTE:
			case FRAGMENT:
			default:
				return false;
			}
		}

		@Override
		public Stage next()
		{
			switch(this)
			{
			case VERTEX:
				return TES_CONTROL;
			case TES_CONTROL:
				return TES_EVAL;
			case TES_EVAL:
				return GEOMETRY;
			case GEOMETRY:
				return FRAGMENT;
			case FRAGMENT:
			case COMPUTE:
			default:
				return null;
			}
		}
	}
	
	
	/**
	 * Returns the {@code Shader} stage.
	 * 
	 * @return  a shader stage
	 * 
	 * 
	 * @see Stage
	 */
	public abstract Stage Stage();
}