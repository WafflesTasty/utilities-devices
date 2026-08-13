package waffles.utils.dev.memory;

import waffles.utils.dacs.files.assets.Image;
import waffles.utils.dev.gfx.assets.frames.GFXFrame;
import waffles.utils.dev.gfx.buffers.hints.BufferHints;
import waffles.utils.dev.gfx.programs.GFXShader;
import waffles.utils.dev.gfx.programs.groups.GFXGroup;
import waffles.utils.dev.gfx.programs.shaders.scripts.SLType;
import waffles.utils.dev.memory.loader.AssetLoader;
import waffles.utils.dev.memory.loader.ProgramLoader;
import waffles.utils.dev.memory.loader.WindowLoader;
import waffles.utils.dev.utilities.assets.AssetData;
import waffles.utils.dev.utilities.assets.AssetHints;
import waffles.utils.tools.patterns.basic.Disposable;
import waffles.utils.tools.patterns.properties.Discernible;

/**
 * A {@code GFXMemory} can generate various hardware-accelerated objects.
 *
 * @author Waffles
 * @since 14 Mar 2025
 * @version 1.1
 */
public interface GFXMemory
{		
	/**
	 * A {@code Data} object can be generated from a {@code GFXMemory}.
	 *
	 * @author Waffles
	 * @since 14 Mar 2025
	 * @version 1.1
	 *
	 * 
	 * @see Discernible
	 * @see Disposable
	 */
	public static interface Data extends Discernible, Disposable
	{
		// NOT APPLICABLE
	}

	/**
	 * Generates an arbitrary object from the {@code GFXMemory}.
	 * 
	 * @param <O>   an object type
	 * @param item  an item type
	 * @param data  item data
	 * @return  a graphics object
	 * 
	 * 
	 * @see GFXItem
	 */
	public default <O> O create(GFXItem item, Object... data)
	{
		switch(item)
		{
		case ASSET:
		{
			AssetHints hnt = (AssetHints) data[0];
			
			return (O) Assets().createAsset(hnt);
		}
		case BUFFER:
		{
			BufferHints hnt = (BufferHints) data[0];
			
			return (O) Assets().createBuffer(hnt);
		}
		case CANVAS:
		{
			GFXFrame frm = (GFXFrame) data[0];
			AssetData d = (AssetData) data[1];
			
			return (O) Assets().createCanvas(frm, d);
		}
		case CURSOR:
		{
			Image icon = (Image) data[0];
			
			int xhot = (int) data[1];
			int yhot = (int) data[2];
			
			return (O) Assets().createCursor(icon, xhot, yhot);
		}
		case FIELD:
		{
			GFXGroup grp =  (GFXGroup) data[0];
			SLType type  =    (SLType) data[1];
			
			int dim = (int) data[2];
			int cnt = (int) data[3];
			
			return (O) Program().createField(grp, type, dim, cnt);
		}
		case FORMAT:
		{
			GFXGroup grp = (GFXGroup) data[0];
			boolean inst =  (boolean) data[1];
			
			return (O) Program().createFormat(grp, inst);
		}
		case FRAME:
			return (O) Window().createFrame();
		case GLOBAL:
		{
			GFXGroup grp =  (GFXGroup) data[0];
			SLType type  =    (SLType) data[1];
			
			int dim = (int) data[2];
			int cnt = (int) data[3];
			
			return (O) Program().createGlobal(grp, type, dim, cnt);
		}
		case GROUP:
			return (O) Program().createGroup();
		case PROGRAM:
			return (O) Program().createProgram();
		case SAMPLER:
		{
			GFXGroup grp = (GFXGroup) data[0];
			
			int dim = (int) data[1];
			int cnt = (int) data[2];
			
			boolean atl = (boolean) data[3];
			
			return (O) Program().createSampler(grp, dim, cnt, atl);
		}
		case SHADER:
		{
			GFXShader s = (GFXShader) data[0];
			return (O) Program().createShader(s);
		}
		default:
			return null;
		}
	}


	/**
	 * Returns a {@code GFXMemory} asset loader.
	 * 
	 * @return  an asset loader
	 * 
	 * 
	 * @see AssetLoader
	 */
	public abstract AssetLoader Assets();
	
	/**
	 * Returns a {@code GFXMemory} program loader.
	 * 
	 * @return  a program loader
	 * 
	 * 
	 * @see ProgramLoader
	 */
	public abstract ProgramLoader Program();
	
	/**
	 * Returns a {@code GFXMemory} window loader.
	 * 
	 * @return  a window loader
	 * 
	 * 
	 * @see WindowLoader
	 */
	public abstract WindowLoader Window();
}