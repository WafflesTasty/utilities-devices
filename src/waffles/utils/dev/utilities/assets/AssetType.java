package waffles.utils.dev.utilities.assets;

/**
 * An {@code AssetType} defines a type of {@code GFXAsset}.
 *
 * @author Waffles
 * @since 17 Mar 2025
 * @version 1.1
 */
public enum AssetType
{
	/**
	 * A 6-faced voxel.
	 */
	VOXEL,
	/**
	 * A 6-faced voxel atlas.
	 */
	VOXEL_MAP,
	/**
	 * A 1-dimensional sprite atlas.
	 */
	SPRITE_1D,
	/**
	 * A 2-dimensional sprite atlas.
	 */
	SPRITE_2D,
	/**
	 * A 1-dimensional flat texture.
	 */
	TEXTURE_1D,
	/**
	 * A 2-dimensional flat texture.
	 */
	TEXTURE_2D,
	/**
	 * A 3-dimensional flat texture.
	 */
	TEXTURE_3D;
}