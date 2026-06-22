package waffles.utils.dev.utilities.scripts;

import waffles.utils.dev.graphics.shaders.groups.programs.GFXShader.Stage;

/**
 * A {@code Definitive} can define itself in a string.
 *
 * @author Waffles
 * @since 09 Jun 2025
 * @version 1.1
 */
@FunctionalInterface
public interface Definitive
{
	/**
	 * Returns a string of the {@code Definitive}.
	 * 
	 * @param s  a shader stage
	 * @return  a definition string
	 * 
	 * 
	 * @see Stage
	 */
	public abstract String define(Stage s);
}