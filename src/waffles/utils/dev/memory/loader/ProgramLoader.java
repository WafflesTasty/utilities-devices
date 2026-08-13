package waffles.utils.dev.memory.loader;

import waffles.utils.dev.gfx.programs.GFXProgram;
import waffles.utils.dev.gfx.programs.GFXShader;
import waffles.utils.dev.gfx.programs.groups.GFXFormat;
import waffles.utils.dev.gfx.programs.groups.GFXGroup;
import waffles.utils.dev.gfx.programs.groups.fields.GFXField;
import waffles.utils.dev.gfx.programs.groups.fields.GFXSampler;
import waffles.utils.dev.gfx.programs.shaders.scripts.SLType;

/**
 * A {@code ProgramLoader} loads programs for a {@code GFXMemory}.
 *
 * @author Waffles
 * @since 14 Mar 2025
 * @version 1.1
 */
public interface ProgramLoader
{	
	/**
	 * Creates a new {@code GFXSampler}.
	 * 
	 * @param grp  a data group
	 * @param dim  a data count
	 * @param cnt  a sampler count
	 * @param atl  an atlas mode
	 * @return     a sampler
	 * 
	 * 
	 * @see GFXSampler
	 * @see GFXGroup
	 */
	public abstract GFXSampler createSampler(GFXGroup grp, int dim, int cnt, boolean atl);
			
	/**
	 * Creates a new global {@code GFXField}.
	 * 
	 * @param grp   a data group
	 * @param type  a data type
	 * @param dim   a data count
	 * @param cnt   a data count
	 * @return      a global
	 * 
	 * 
	 * @see GFXField
	 * @see GFXGroup
	 * @see SLType
	 */
	public abstract GFXField<?> createGlobal(GFXGroup grp, SLType type, int dim, int cnt);

	/**
	 * Creates a new format {@code GFXField}.
	 * 
	 * @param grp   a data group
	 * @param type  a data type
	 * @param dim   a data dimension
	 * @param cnt   a data count
	 * @return      a field
	 * 
	 * 
	 * @see GFXField
	 * @see GFXGroup
	 * @see SLType
	 */
	public abstract GFXField<?> createField(GFXGroup grp, SLType type, int dim, int cnt);
	
	/**
	 * Creates a new {@code GFXFormat}.
	 * 
	 * @param grp  a data group
	 * @param ins  an instance mode
	 * @return     a format
	 * 
	 * 
	 * @see GFXFormat
	 * @see GFXGroup
	 */
	public abstract GFXFormat createFormat(GFXGroup grp, boolean ins);
	
	/**
	 * Creates a new {@code GFXShader}.
	 * 
	 * @param s  a shader source
	 * @return   a shader
	 * 
	 * 
	 * @see GFXShader
	 */
	public abstract GFXShader createShader(GFXShader s);

	/**
	 * Creates a new {@code GFXProgram}.
	 * 
	 * @return  a shader program
	 * 
	 * 
	 * @see GFXProgram
	 */
	public abstract GFXProgram createProgram();

	/**
	 * Creates a new {@code GFXGroup}.
	 * 
	 * @return  a data group
	 * 
	 * 
	 * @see GFXGroup
	 */
	public abstract GFXGroup createGroup();	
}