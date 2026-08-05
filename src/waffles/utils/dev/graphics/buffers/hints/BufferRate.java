package waffles.utils.dev.graphics.buffers.hints;

/**
 * A {@code BufferRate} defines an access rate for a {@code GFXBuffer}.
 * 
 * @author Waffles
 * @since Sep 15, 2016
 * @version 1.0
 */
public enum BufferRate
{
	/**
	 * A buffer updated only once.
	 */
	STATIC,
	/**
	 * A buffer updated occasionally.
	 */
	DYNAMIC,
	/**
	 * A buffer constantly updated.
	 */
	STREAM;
}