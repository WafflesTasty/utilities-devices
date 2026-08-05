package waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf;

import waffles.utils.dev.graphics.programs.groups.fields.GFXSampler;
import waffles.utils.dev.graphics.programs.shaders.scripts.SLType;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.Uniform;

/**
 * A {@code UNFSampler} defines a {@code Uniform} for assets.
 *
 * @author Waffles
 * @since May 28, 2026
 * @version 1.1
 *
 * 
 * @see Uniform
 */
public class UNFSampler extends Uniform
{
	/**
	 * Creates a new {@code UNFSampler}.
	 * 
	 * @param l  a data label
	 * @param s  a data source
	 * 
	 * 
	 * @ßee GFXSampler
	 */
	public UNFSampler(String l, GFXSampler s)
	{
		super(SLType.SAMPLER, l, s);
	}
	
	/**
	 * Checks if the {@code UNFSampler} is an atlas.
	 * 
	 * @return  {@code true} if an atlas
	 */
	public boolean isAtlas()
	{
		return Field().isAtlas();
	}
	
	
	@Override
	public GFXSampler Field()
	{
		return (GFXSampler) super.Field();
	}
	
	@Override
	public String DataType()
	{
		String dtt = "";
		switch(Dimension())
		{
		case 1:
			dtt = "sampler1D"; break;
		case 2:
			dtt = "sampler2D"; break;
		case 3:
			dtt = "samplerCube"; break;
		default:
			break;
		}
		
		if(Field().isAtlas())
		{
			dtt += "Array";
		}
		
		return dtt;
	}
}