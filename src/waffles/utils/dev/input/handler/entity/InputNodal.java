package waffles.utils.dev.input.handler.entity;

import waffles.utils.dev.input.InputEvent;
import waffles.utils.dev.input.handler.InputHandler;
import waffles.utils.geom.spaces.arboreal.nodal.SpatialNodal;
import waffles.utils.sets.utilities.arboreal.Nodal;
import waffles.utils.sets.utilities.arboreal.Node;
import waffles.utils.tools.patterns.properties.checks.Visibility;

/**
 * An {@code InputNodal} defines an {@code InputEntity} with a parent-child relationship.
 *
 * @author Waffles
 * @since Apr 12, 2026
 * @version 1.1
 *
 * 
 * @see SpatialNodal
 * @see InputEntity
 * @see Visibility
 */
public interface InputNodal extends InputEntity, SpatialNodal, Visibility
{
	/**
	 * An {@code InputNodal.Handler} propagates input events in an {@code InputNodal}.
	 *
	 * @author Waffles
	 * @since Apr 12, 2026
	 * @version 1.1
	 *
	 *
	 * @param <E>  an event type
	 * @see InputHandler
	 * @see InputEvent
	 */
	public static interface Handler<E extends InputEvent> extends InputHandler<E>
	{
		/**
		 * Returns the node of the {@code Handler}.
		 * 
		 * @return  a nodal entity
		 * 
		 * 
		 * @see InputNodal
		 */
		public abstract InputNodal Entity();
		
		
		@Override
		public default void onUpdate(long time)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof InputNodal)
				{
					InputNodal n = (InputNodal) c;
					if(n.isVisible())
					{
						InputHandler<E> h = n.Handler(Tool());
						h.onUpdate(time);					
					}
				}
			}
		}
				
		@Override
		public default boolean onDisarm(E evt)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof InputNodal)
				{
					InputNodal n = (InputNodal) c;
					if(n.isVisible())
					{
						InputHandler<E> h = n.Handler(Tool());
						if(h.onDisarm(evt))
						{
							return true;
						}				
					}
				}
			}

			return false;
		}
		
		@Override
		public default boolean onHold(E evt)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof InputNodal)
				{
					InputNodal n = (InputNodal) c;
					if(n.isVisible())
					{
						InputHandler<E> h = n.Handler(Tool());
						if(h.onHold(evt))
						{
							return true;
						}				
					}
				}
			}

			return false;
		}
		
		@Override
		public default boolean onArm(E evt)
		{
			Node node = Entity().Arch();
			for(Nodal c : node.Children())
			{
				if(c instanceof InputNodal)
				{
					InputNodal n = (InputNodal) c;
					if(n.isVisible())
					{
						InputHandler<E> h = n.Handler(Tool());
						if(h.onArm(evt))
						{
							return true;
						}				
					}
				}
			}

			return false;
		}
	}


	/**
	 * Returns the parent of the {@code InputNodal}.
	 * 
	 * @return  a nodal parent
	 */
	public default InputNodal Parent()
	{
		return (InputNodal) Arch().Parent();
	}
}