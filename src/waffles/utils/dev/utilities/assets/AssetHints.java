package waffles.utils.dev.utilities.assets;

import waffles.utils.sets.utilities.indexed.coords.Coordinator;

/**
 * An {@code AssetHints} defines settings for a {@code GFXAsset}.
 *
 * @author Waffles
 * @since Jun 18, 2026
 * @version 1.1
 *
 * 
 * @see Coordinator
 */
public interface AssetHints extends Coordinator
{
	/**
	 * Returns the asset data.
	 * 
	 * @return  a data type
	 * 
	 * 
	 * @see AssetData
	 */
	public abstract AssetData Data();
	
	/**
	 * Returns the asset type.
	 * 
	 * @return  an asset type
	 * 
	 * 
	 * @see AssetType
	 */
	public abstract AssetType Type();
		
	
	/**
	 * Returns a total levels of detail.
	 * 
	 * @return  a level count
	 */
	public default int LODCount()
	{
		return MaxLOD() - MinLOD() + 1;
	}
	
	/**
	 * Returns a minimum level of detail.
	 * 
	 * @return  a minimum level
	 */
	public default int MinLOD()
	{
		return 0;
	}
	
	/**
	 * Returns a maximum level of detail.
	 * 
	 * @return  a maximum level
	 */
	public default int MaxLOD()
	{
		return MinLOD() + LODCount() - 1;
	}
}