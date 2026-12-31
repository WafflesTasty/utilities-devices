package waffles.utils.dev.window.frames;

import waffles.utils.dev.gfx.assets.GFXAsset;
import waffles.utils.dev.window.frames.canvas.GFXCanvas;
import waffles.utils.tools.patterns.properties.Discernible;

/**
 * A {@code GFXSurface} defines a single surface of a {@code GFXFrame}.
 * 
 * @author Waffles
 * @since Jun 19, 2026
 * @version 1.1
 */
public interface GFXSurface
{
	/**
	 * An {@code Attachment} defines a {@code GFXSurface} type.
	 *
	 * @author Waffles
	 * @since 09 Feb 2023
	 * @version 1.0
	 * 
	 * 
	 * @see Discernible
	 */
	public static enum Attachment implements Discernible
	{
		/**
		 * Color buffer 0.
		 */
		COLOR_0(0),
		/**
		 * Color buffer 1.
		 */
		COLOR_1(1),
		/**
		 * Color buffer 2.
		 */
		COLOR_2(2),
		/**
		 * Color buffer 3.
		 */
		COLOR_3(3),
		/**
		 * Color buffer 4.
		 */
		COLOR_4(4),
		/**
		 * Color buffer 5.
		 */
		COLOR_5(5),
		/**
		 * Color buffer 6.
		 */
		COLOR_6(6),
		/**
		 * Color buffer 7.
		 */
		COLOR_7(7),
		/**
		 * Color buffer 8.
		 */
		COLOR_8(8),
		/**
		 * Color buffer 9.
		 */
		COLOR_9(9),
		/**
		 * Color buffer 10.
		 */
		COLOR_10(10),
		/**
		 * Color buffer 11.
		 */
		COLOR_11(11),
		/**
		 * Color buffer 12.
		 */
		COLOR_12(12),
		/**
		 * Color buffer 13.
		 */
		COLOR_13(13),
		/**
		 * Color buffer 14.
		 */
		COLOR_14(14),
		/**
		 * Color buffer 15.
		 */
		COLOR_15(15),
		/**
		 * Color buffer 16.
		 */
		COLOR_16(16),
		/**
		 * Color buffer 17.
		 */
		COLOR_17(17),
		/**
		 * Color buffer 18.
		 */
		COLOR_18(18),
		/**
		 * Color buffer 19.
		 */
		COLOR_19(19),
		/**
		 * Color buffer 20.
		 */
		COLOR_20(20),
		/**
		 * Color buffer 21.
		 */
		COLOR_21(21),
		/**
		 * Color buffer 22.
		 */
		COLOR_22(22),
		/**
		 * Color buffer 23.
		 */
		COLOR_23(23),
		/**
		 * Color buffer 24.
		 */
		COLOR_24(24),
		/**
		 * Color buffer 25.
		 */
		COLOR_25(25),
		/**
		 * Color buffer 26.
		 */
		COLOR_26(26),
		/**
		 * Color buffer 27.
		 */
		COLOR_27(27),
		/**
		 * Color buffer 28.
		 */
		COLOR_28(28),
		/**
		 * Color buffer 29.
		 */
		COLOR_29(29),
		/**
		 * Color buffer 30.
		 */
		COLOR_30(30),
		/**
		 * Color buffer 31.
		 */
		COLOR_31(31),
		
		/**
		 * Depth buffer.
		 */
		DEPTH(0),
		/**
		 * Depth & stencil buffer.
		 */
		DEPTH_STENCIL(0),
		/**
		 * Stencil buffer.
		 */
		STENCIL(0),
		/**
		 * No buffer.
		 */
		NONE(0);
		
		
		private int idx;
		
		Attachment(int idx)
		{
			this.idx = idx;
		}
		
		@Override
		public int ID()
		{
			return idx;
		}
	}

	
	/**
	 * Detaches an asset from the {@code GFXSurface}.
	 * 
	 * @param lod  a level of detail
	 */
	public abstract void detach(int lod);
	
	/**
	 * Attaches a canvas to the {@code GFXSurface}.
	 * 
	 * @param cvs  a graphics canvas
	 * @param lod  a level of detail
	 * 
	 * 
	 * @see GFXCanvas
	 */
	public abstract void attach(GFXCanvas cvs, int lod);
			
	/**
	 * Attaches an asset to the {@code GFXSurface}.
	 * 
	 * @param ast  a graphics asset
	 * @param lod  a level of detail
	 * 
	 * 
	 * @see GFXAsset
	 */
	public abstract void attach(GFXAsset ast, int lod);
	
	
	/**
	 * Attaches a canvas to the {@code GFXSurface}.
	 * 
	 * @param cvs  a graphics canvas
	 * 
	 * 
	 * @see GFXCanvas
	 */
	public default void attach(GFXCanvas cvs)
	{
		attach(cvs, 0);
	}
			
	/**
	 * Attaches an asset to the {@code GFXSurface}.
	 * 
	 * @param ast  a graphics asset
	 * 
	 * 
	 * @see GFXAsset
	 */
	public default void attach(GFXAsset ast)
	{
		attach(ast, 0);
	}
	
	
	/**
	 * Returns the surface {@code Attachment}.
	 * 
	 * @return  an attachment point
	 * 
	 * 
	 * @see Attachment
	 */
	public abstract Attachment Attachment();

	/**
	 * Returns the parent {@code GFXFrame}.
	 * 
	 * @return  a parent frame
	 * 
	 * 
	 * @see GFXFrame
	 */
	public abstract GFXFrame Frame();
}