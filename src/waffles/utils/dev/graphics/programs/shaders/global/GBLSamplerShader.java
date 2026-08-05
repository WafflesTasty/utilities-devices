package waffles.utils.dev.graphics.programs.shaders.global;

import waffles.utils.dev.graphics.assets.GFXAsset;
import waffles.utils.dev.graphics.programs.groups.fields.GFXSampler;
import waffles.utils.dev.graphics.programs.shaders.VariableShader;
import waffles.utils.dev.graphics.programs.shaders.scripts.funcs.Sampler;
import waffles.utils.dev.graphics.programs.shaders.scripts.funcs.Texeler;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVariable;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.SLVector;
import waffles.utils.dev.graphics.programs.shaders.scripts.vars.binds.unf.UNFSampler;

/**
 * A {@code GBLSamplerShader} defines a {@code VariableShader} with a sampler global.
 *
 * @author Waffles
 * @since Jan 6, 2024
 * @version 1.1
 * 
 * 
 * @see VariableShader
 */
public interface GBLSamplerShader extends VariableShader
{	
	/**
	 * Defines a sampler parameter label.
	 */
	public static String P_SAMPLER = "Sampler";
	
	/**
	 * A {@code Format} defines the settings for a {@code GBLSamplerShader}.
	 *
	 * @author Waffles
	 * @since 19 Feb 2020
	 * @version 1.1
	 * 
	 * 
	 * @see VariableShader
	 */
	public static interface Format extends VariableShader.Format
	{
		/**
		 * Returns the sampler {@code GFXGlobal}.
		 * 
		 * @return  a sampler global
		 * 
		 * 
		 * @see GFXSampler
		 */
		public abstract GFXSampler GBLSampler();
		
		
		/**
		 * Changes texture assets in the {@code Format}.
		 * By default, the first asset is loaded
		 * into the first sampler.
		 * 
		 * @param ast  an asset array
		 * 
		 * 
		 * @see GFXAsset
		 */
		public default void set(GFXAsset... ast)
		{
			set(0, ast);
		}
		
		/**
		 * Changes texture assets in the {@code Format}.
		 * 
		 * @param idx  a sampler index
		 * @param ast  an asset array
		 * 
		 * 
		 * @see GFXAsset
		 */
		public default void set(int idx, GFXAsset... ast)
		{			
			GBLSampler().set(idx, ast);
		}
			
		
		/**
		 * Returns the sampler {@code Uniform}.
		 * 
		 * @return  a sampler uniform
		 * 
		 * 
		 * @see UNFSampler
		 */
		public default UNFSampler UNFSampler()
		{
			return new UNFSampler(P_SAMPLER, GBLSampler());
		}
		
		
		/**
		 * Returns the sampler {@code Function}.
		 * 
		 * @return  a sampler function
		 * 
		 * 
		 * @see Sampler
		 */
		public default Sampler Sampler()
		{
			return new Sampler(UNFSampler());
		}
		
		/**
		 * Returns the texeler {@code Function}.
		 * 
		 * @return  a texeler function
		 * 
		 * 
		 * @see Texeler
		 */
		public default Texeler Texeler()
		{
			return new Texeler(UNFSampler());
		}		
	}
		
		
	/**
	 * Returns a variable call of the {@code Texeler}.
	 * 
	 * @param i  an index string
	 * @param v  a coordinate vector
	 * @param l  a detail vector
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public default String texel(String i, SLVector<?> v, SLVector<?> l)
	{
		return Format().Texeler().call(i, v, l);
	}
	
	/**
	 * Returns a variable call of the {@code Texeler}.
	 * 
	 * @param i  an index vector
	 * @param v  a coordinate vector
	 * @param l  a detail vector
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public default String texel(SLVector<?> i, SLVector<?> v, SLVector<?> l)
	{
		return Format().Texeler().call(i, v, l);
	}
		
	/**
	 * Returns a variable call of the {@code Texeler}.
	 * 
	 * @param v  a coordinate vector
	 * @param l  a detail vector
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public default String texel(SLVector<?> v, SLVector<?> l)
	{
		return Format().Texeler().call(v, l);
	}

	
	/**
	 * Returns a variable call of the {@code Sampler}.
	 * 
	 * @param i  an index string
	 * @param v  a coordinate vector
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public default String sample(String i, SLVector<?> v)
	{
		return Format().Sampler().call(i, v);
	}
	
	/**
	 * Returns a variable call of the {@code Sampler}.
	 * 
	 * @param i  an index vector
	 * @param v  a coordinate vector
	 * @return   a call string
	 * 
	 * 
	 * @see SLVector
	 */
	public default String sample(SLVector<?> i, SLVector<?> v)
	{
		return Format().Sampler().call(i, v);
	}
		
	/**
	 * Returns a variable call of the {@code Sampler}.
	 * 
	 * @param v  a coordinate vector
	 * @return   a call string
	 * 
	 * 
	 * @see SLVariable
	 */
	public default String sample(SLVariable v)
	{
		return Format().Sampler().call(v);
	}
	
	
	@Override
	public abstract Format Format();
	
	@Override
	public default String Globals()
	{
		UNFSampler unf = Format().UNFSampler();
		return unf.define(Stage());
	}
}