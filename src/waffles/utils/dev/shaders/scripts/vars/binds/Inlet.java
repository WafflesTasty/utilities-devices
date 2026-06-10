package waffles.utils.dev.shaders.scripts.vars.binds;

import waffles.utils.dev.memory.GFXData;
import waffles.utils.dev.memory.GFXField;
import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.vars.SLBinding;
import waffles.utils.dev.shaders.scripts.vars.SLCouple;
import waffles.utils.dev.shaders.scripts.vars.SLVariable;
import waffles.utils.sys.memory.shaders.GFXShader.Stage;

/**
 * An {@code Inlet} defines an {@code SLBinding} as an input field.
 *
 * @author Waffles
 * @since 09 Jun 2025
 * @version 1.1
 *
 * 
 * @see SLVariable
 * @see SLBinding
 */
public class Inlet extends SLVariable.Base implements SLBinding
{
	private int index;
	private boolean perPatch;

	/**
	 * Creates a new {@code Inlet}.
	 * 
	 * @param t  a data type
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public Inlet(SLType t, String l, GFXField d)
	{
		this(t, l, d.ID(), d);
	}
	
	public Inlet(SLCouple c, int i)
	{
		super(c.Type(), c.Dimension(), c.Label());
	}

	/**
	 * Creates a new {@code Inlet}.
	 * 
	 * @param t  a data type
	 * @param l  a data label
	 * @param i  a data index
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXData
	 */
	public Inlet(SLType t, String l, int i, GFXData d)
	{
		super(t, l, d);
		perPatch = false;
		index = i;
	}
	
	/**
	 * Changes the patch mode of the {@code Inlet}.
	 * 
	 * @param patch  a per-patch mode
	 */
	public void setPerPatch(boolean patch)
	{
		perPatch = patch;
	}
	
	/**
	 * Returns the patch mode of the {@code Inlet}.
	 * 
	 * @return  a per-patch mode
	 */
	public boolean isPerPatch()
	{
		return perPatch;
	}
	
	
	@Override
	public String define(Stage s)
	{
		String dcl = "in " + declare();
		switch(s)
		{
		case TES_CONTROL:
		case GEOMETRY:
		{
			dcl += "[]";
			break;
		}
		case TES_EVAL:
		{
			if(isPerPatch())
				dcl = "patch " + dcl;
			else
				dcl += "[]";
			break;
		}
		case VERTEX:
		case FRAGMENT:
		case COMPUTE:
		default:
			break;
		
		}		

		String def = "\r\n";
		def = "\r\n" + Header() + "\r\n";
		def += dcl + ";" + "\r\n";
		return def;
	}
	
	@Override
	public String Label()
	{
		return "i_" + super.Label();
	}

	@Override
	public long Index()
	{
		return index;
	}
}