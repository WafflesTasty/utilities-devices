package waffles.utils.dev.shaders.scripts.vars;

import waffles.utils.dev.memory.GFXField;
import waffles.utils.dev.shaders.scripts.SLField;
import waffles.utils.dev.shaders.scripts.SLType;
import waffles.utils.dev.shaders.scripts.vars.binds.Inlet;
import waffles.utils.dev.shaders.scripts.vars.binds.Outlet;
import waffles.utils.dev.shaders.scripts.vars.binds.ipt.IPTFloat;
import waffles.utils.dev.shaders.scripts.vars.binds.ipt.IPTInteger;
import waffles.utils.dev.shaders.scripts.vars.binds.ipt.IPTMatrix;
import waffles.utils.dev.shaders.scripts.vars.binds.opt.OPTFloat;
import waffles.utils.dev.shaders.scripts.vars.binds.opt.OPTInteger;
import waffles.utils.dev.shaders.scripts.vars.binds.opt.OPTMatrix;
import waffles.utils.sys.memory.shaders.GFXShader;
import waffles.utils.sys.memory.shaders.GFXShader.Stage;

/**
 * A {@code SLCouple} defines an {@code SLField} coupled across multiple shader stages.
 *
 * @author Waffles
 * @since 30 Jun 2025
 * @version 1.1
 *
 * 
 * @see SLField
 */
public class SLCouple extends SLField.Base
{	
	private int[] index;
	
	/**
	 * Creates a new {@code SLCouple}.
	 * 
	 * @param t  a data type
	 * @param l  a data label
	 * @param i  a data index
	 * @param f  a data field
	 * 
	 * 
	 * @see GFXField
	 */
	public SLCouple(SLType t, String l, int[] i, GFXField<?> f)
	{
		super(t, l, f);
		index = i;
	}
	
	/**
	 * Returns a {@code SLCouple} index.
	 * 
	 * @param s  a shader stage
	 * @return   a location index
	 * 
	 * 
	 * @see GFXShader
	 */
	public int index(Stage s)
	{
		if(s == null)
			return -1;
		
		switch(s)
		{
		case VERTEX:
			return ID();
		case TES_CONTROL:
			return index[0];
		case TES_EVAL:
			return index[1];
		case GEOMETRY:
			return index[2];
		case FRAGMENT:
			return index[3];
		case COMPUTE:
		default:
			return -1;
		}
	}

	
	/**
	 * Returns a {@code SLCouple} input.
	 * 
	 * @param s  a shader stage
	 * @return   an input
	 * 
	 * 
	 * @see Inlet
	 */
	public <I extends Inlet> I input(Stage s)
	{
		int idx = index(s);
		
		Inlet ipt;
		switch(Type())
		{
		case FLOAT:
			ipt = new IPTFloat(Label(), idx, Field()); break;
		case INTEGER:
			ipt = new IPTInteger(Label(), idx, Field()); break;
		case MATRIX:
			ipt = new IPTMatrix(Label(), idx, Field()); break;
		case SAMPLER:
		case DOUBLE:
		default:
			ipt = new Inlet(Type(), Label(), idx, Field()); break;
		}
		
		ipt.setPerPatch(isPerPatch());
		return (I) ipt;
	}
	
	/**
	 * Returns a {@code SLCouple} output.
	 * 
	 * @param s  a shader stage
	 * @return   an output
	 * 
	 * 
	 * @see Outlet
	 */
	public <O extends Outlet> O output(Stage s)
	{
		Stage next = s.next();
		
		int idx = -1;
		while(next != null)
		{
			idx = index(next);
			next = next.next();
			if(idx != -1)
				break;
		}

		
		Outlet opt;
		switch(Type())
		{
		case FLOAT:
			opt = new OPTFloat(Label(), idx, Field()); break;
		case INTEGER:
			opt = new OPTInteger(Label(), idx, Field()); break;
		case MATRIX:
			opt = new OPTMatrix(Label(), idx, Field()); break;
		case SAMPLER:
		case DOUBLE:
		default:
			opt = new Outlet(Type(), Label(), idx, Field()); break;
		}
		
		opt.setPerPatch(isPerPatch());
		return (O) opt;
	}

	
	/**
	 * Constructs a {@code SLCouple} connect string.
	 * 
	 * @param s  a shader stage
	 * @param o  an output index
	 * @param i  an input index
	 * @return   a connect string
	 */
	public String connect(Stage s, int o, int i)
	{
		Inlet ipt = input(s);
		Outlet opt = output(s);
		String src = "";
		
		if(0 <= o)
			src += opt.index(o);
		else
		{
			src += opt.Label();
			if(s == Stage.TES_CONTROL
			&& !isPerPatch())
			{
				src += "[gl_InvocationID]";
			}
		}

		src += " = ";
		if(0 <= i)
			src += ipt.index(i);
		else
		{
			src += ipt.Label();
			if(s == Stage.TES_CONTROL)
			{
				src += "[gl_InvocationID]";
			}
		}		
		
		return src;
	}
	
	/**
	 * Constructs a {@code SLCouple} connect string.
	 * 
	 * @param s  a shader stage
	 * @return   a connect string
	 */
	public String connect(Stage s)
	{
		return connect(s, -1, -1);
	}
}