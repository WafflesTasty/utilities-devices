package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf;

import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Uniform;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.data.SLMatrix;

/**
 * An {@code UNFMatrix} defines a matrix {@code Uniform}.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see SLMatrix
 * @see Uniform
 */
public class UNFMatrix extends Uniform implements SLMatrix
{
	/**
	 * Creates a new {@code UNFMatrix}.
	 * 
	 * @param l  a data label
	 * @param s  a data source
	 * 
	 * 
	 * @ßee GFXField
	 */
	public UNFMatrix(String l, GFXField<?> s)
	{
		super(SLType.MATRIX, l, s);
	}
}