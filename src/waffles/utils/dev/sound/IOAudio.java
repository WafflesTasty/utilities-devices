package waffles.utils.dev.sound;

import javax.sound.sampled.AudioFormat;

import waffles.utils.dev.IODevice;

/**
 * An {@code IOAudio} handles audio playback in an {@link IODevice}.
 *
 * @author Waffles
 * @since 21 Mar 2025
 * @version 1.1
 */
public interface IOAudio
{
	/**
	 * A {@code Settings} defines settings for an {@code IOAudio}.
	 *
	 * @author Waffles
	 * @since 17 Jul 2020
	 * @version 1.0
	 */
	public static interface Settings
	{	
		/**
		 * Returns the {@code AudioFormat}.
		 * 
		 * @return  an audio format
		 * 
		 * 
		 * @see AudioFormat
		 */
		public abstract AudioFormat Format();
		
		/**
		 * Changes the {@code AudioFormat}.
		 * 
		 * @param f  an audio format
		 * 
		 * 
		 * @see AudioFormat
		 */
		public abstract void setFormat(AudioFormat f);
		
		/**
		 * Changes the {@code Audio} chunk size.
		 * 
		 * @param s  a chunk size
		 */
		public abstract void setChunkSize(int s);
				
		/**
		 * Returns the {@code Audio} chunk size.
		 * 
		 * @return  a chunk size
		 */
		public abstract int ChunkSize();
	}
	
	
	/**
	 * Returns an {@code IOAudio} audio format.
	 * 
	 * @return  an audio format
	 * 
	 * 
	 * @see AudioFormat
	 */
	public abstract AudioFormat Format();
	
	/**
	 * Returns an {@code IOAudio} chunk size.
	 * 
	 * @return  a chunk size
	 */
	public abstract int ChunkSize();
}