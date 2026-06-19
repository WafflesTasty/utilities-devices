package waffles.utils.dev.utilities.assets.sprite;

import waffles.utils.dev.utilities.assets.AssetHints;
import waffles.utils.geom.shapes.points.Arrow;

/**
 * An {@code SpriteHints} defines settings for a {@code GFXSpriteMap}.
 *
 * @author Waffles
 * @since Jun 18, 2026
 * @version 1.1
 *
 * 
 * @see AssetHints
 */
public interface SpriteHints extends AssetHints
{
	/**
	 * Returns a total sprite count.
	 * 
	 * @return  a sprite count
	 */
	public default int SpriteCount()
	{
		int ord = Order() - 1;
		return Dimensions()[ord];
	}
	
	
	@Override
	public default int[] Dimensions()
	{
		int ord = Dimension();
		int[] dim = new int[ord + 1];
		for(int k = 0; k < ord; k++)
		{
			dim[k] = (int) Scale().aff(k);
		}
		
		dim[ord] = SpriteCount();
		return dim;
	}
	
	@Override
	public default Arrow Scale()
	{
		int dim = Order() - 1;
		float[] scl = new float[dim];
		for(int k = 0; k < dim; k++)
		{
			scl[k] = Dimensions()[k];
		}
		
		return new Arrow(scl);
	}
}