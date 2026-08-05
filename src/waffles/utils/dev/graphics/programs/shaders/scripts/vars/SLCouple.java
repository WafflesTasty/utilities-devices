package waffles.utils.dev.graphics.programs.shaders.scripts.vars;

import waffles.utils.dev.graphics.programs.GFXProgram;
import waffles.utils.dev.graphics.programs.GFXShader;
import waffles.utils.dev.graphics.programs.GFXShader.Stage;
import waffles.utils.dev.graphics.programs.groups.fields.GFXField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLField;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Input;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Output;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.ipt.IPTFloat;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.ipt.IPTInteger;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.ipt.IPTMatrix;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.opt.OPTFloat;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.opt.OPTInteger;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.opt.OPTMatrix;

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
		int ex = GFXProgram.X;
		if(s == null)
		{
			return ex;
		}
		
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
			return ex;
		}
	}

	
	/**
	 * Returns a {@code SLCouple} input.
	 * 
	 * @param s  a shader stage
	 * @return   an input
	 * 
	 * 
	 * @see Input
	 */
	public <I extends Input> I input(Stage s)
	{
		int idx = index(s);
		
		Input ipt;
		switch(Type())
		{
		case FLOAT:
			ipt = new IPTFloat(this, idx); break;
		case INTEGER:
			ipt = new IPTInteger(this, idx); break;
		case MATRIX:
			ipt = new IPTMatrix(this, idx); break;
		case SAMPLER:
		case DOUBLE:
		default:
			ipt = new Input(this, idx); break;
		}

		return (I) ipt;
	}
	
	/**
	 * Returns a {@code SLCouple} output.
	 * 
	 * @param s  a shader stage
	 * @return   an output
	 * 
	 * 
	 * @see Output
	 */
	public <O extends Output> O output(Stage s)
	{
		Stage next = s.next();
		int ex = GFXProgram.X;
		
		int idx = ex;
		while(next != null)
		{
			idx = index(next);
			next = next.next();
			if(idx != ex)
				break;
		}

		
		Output opt;
		switch(Type())
		{
		case FLOAT:
			opt = new OPTFloat(this, idx); break;
		case INTEGER:
			opt = new OPTInteger(this, idx); break;
		case MATRIX:
			opt = new OPTMatrix(this, idx); break;
		case SAMPLER:
		case DOUBLE:
		default:
			opt = new Output(this, idx); break;
		}
		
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
		Input ipt = input(s);
		Output opt = output(s);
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