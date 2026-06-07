package waffles.utils.dev.utilities.scripts.errors;

/**
 * A {@code ScriptError} is thrown during shader scripting errors.
 *
 * @author Waffles
 * @since 09 Jun 2025
 * @version 1.1
 *
 * 
 * @see RuntimeException
 */
public class ScriptError extends RuntimeException
{
	private static final long serialVersionUID = 1867096748477719454L;
	
	
	/**
	 * Creates a new {@code ScriptError}.
	 * 
	 * @param desc  a description text
	 */
	public ScriptError(String desc)
	{
		super(desc);
	}
}