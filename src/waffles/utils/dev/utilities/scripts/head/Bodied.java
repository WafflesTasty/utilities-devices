package waffles.utils.dev.utilities.scripts.head;

/**
 * A {@code Bodied} defines a header and body string.
 *
 * @author Waffles
 * @since Jun 7, 2026
 * @version 1.1
 *
 * 
 * @see Headed
 */
public interface Bodied extends Headed
{
	/**
	 * Returns a body {@code String}.
	 * 
	 * @return  a body
	 */
	public abstract String Body();
}