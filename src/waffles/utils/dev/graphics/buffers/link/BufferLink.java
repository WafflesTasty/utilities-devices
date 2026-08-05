package waffles.utils.dev.graphics.buffers.link;

import waffles.utils.dacs.utilities.DataLink;
import waffles.utils.dev.input.InputDevice.Poll;
import waffles.utils.sets.CountableSet;
import waffles.utils.tools.patterns.basic.Disposable;

/**
 * A {@code BufferLink} defines a generic data buffer link.
 *
 * @author Waffles
 * @since 29 Nov 2023
 * @version 1.1
 * 
 * 
 * @param <A>  an access type
 * @see CountableSet
 * @see Disposable
 * @see DataLink
 */
public interface BufferLink<A> extends CountableSet, Disposable, DataLink<A, Poll>
{
	// NOT APPLICABLE
}