package waffles.utils.dev.shaders.scripts.vars.binds;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.memory.GFXField;
import waffles.utils.dev.shaders.scripts.SLField;
import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.vars.SLBinding;
import waffles.utils.dev.shaders.scripts.vars.SLVariable;
import waffles.utils.sys.memory.shaders.GFXShader.Stage;

/**
 * An {@code Outlet} defines an {@code SLBinding} as an output field.
 *
 * @author Waffles
 * @since 09 Jun 2025
 * @version 1.1
 *
 * 
 * @see SLVariable
 * @see SLBinding
 * @see SLField
 */
public class Outlet extends SLVariable.Base implements SLBinding, SLField
{
	private int index;
	private boolean perPatch;
	
	/**
	 * Creates a new {@code Outlet}.
	 * 
	 * @param t  a data type
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public Outlet(SLType t, String l, GFXData d)
	{
		this(t, l, 0, d);
	}

	/**
	 * Creates a new {@code Outlet}.
	 * 
	 * @param t  a data type
	 * @param l  a data label
	 * @param i  a data index
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public Outlet(SLType t, String l, int i, GFXData d)
	{
		super(t, l, d);
		perPatch = false;
		index = i;
	}

	/**
	 * Changes the patch mode of the {@code Outlet}.
	 * 
	 * @param patch  a per-patch mode
	 */
	public void setPerPatch(boolean patch)
	{
		perPatch = patch;
	}
	
	/**
	 * Returns the patch mode of the {@code Outlet}.
	 * 
	 * @return  a per-patch mode
	 */
	public boolean isPerPatch()
	{
		return perPatch;
	}
	
	
	@Override
	public GFXField<?> Field()
	{
		return (GFXField<?>) super.Field();
	}
	
	@Override
	public String define(Stage s)
	{
		String dcl = "out " + declare();
		if(s == Stage.TES_CONTROL)
		{
			if(isPerPatch())
				dcl = "patch " + dcl;
			else
				dcl = dcl + "[]";
		}
		
		if(s.hasNext())
		{
			String def = "\r\n";
			def = "\r\n" + Header() + "\r\n";
			def += dcl + ";" + "\r\n";
			return def;
		}
		
		return dcl + ";" + "\r\n";
	}
	
	@Override
	public String Label()
	{
		return "o_" + super.Label();
	}

	@Override
	public long Index()
	{
		return index;
	}
}