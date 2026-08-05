package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds;

import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLBinding;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLCouple;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;

/**
 * An {@code Input} defines an {@code SLBinding} as an input field.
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
public class Input extends SLVariable.Base implements SLBinding, SLField
{
	private int index;
	private SLCouple couple;

	/**
	 * Creates a new {@code Input}.
	 * 
	 * @param cpl  a data couple
	 * @param idx  a data index
	 * 
	 * 
	 * @see SLCouple
	 */
	public Input(SLCouple cpl, int idx)
	{
		super(cpl.Type(), cpl.Dimension(), cpl.Label());
		index = idx; couple = cpl;
	}
	
	/**
	 * Creates a new {@code Input}.
	 * 
	 * @param t  a data type
	 * @param l  a data label
	 * @param d  a data source
	 * 
	 * 
	 * @see GFXField
	 * @see SLType
	 */
	public Input(SLType t, String l, GFXField<?> d)
	{
		super(t, l, d);
		index = d.ID();
	}
	

	@Override
	public boolean isPerPatch()
	{
		if(couple != null)
		{
			return couple.isPerPatch();
		}
		
		return false;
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
	public int ID()
	{
		return index;
	}
}