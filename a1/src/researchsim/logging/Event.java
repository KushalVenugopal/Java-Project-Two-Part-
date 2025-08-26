package researchsim.logging;

import researchsim.entities.Entity;
import researchsim.map.Coordinate;

/**
 * An event that occurs in the Scenario. 
 * An event occurs between an Entity and a Coordinate.
 */
public abstract class Event {

    /** The entity involved in the event. */
    private Entity entity;
    /** The target coordinate of the event. */
    private Coordinate coordinate;

    /**
     * Creates a new Event of an entity completing some action on a coordinate. 
     * The coordinate that the event was initiated on (where the entity is) is also recorded.
     * @param entity the entity completing some action
     * @param coordinate the coordinate that is being actioned (the target of the event)
     */
    public Event(Entity entity, Coordinate coordinate) {
        this.entity = entity;
        this.coordinate = coordinate;
    }

    /**
     * Returns the target coordinate of the event.
     * @return target coordinate
     */
    public Coordinate getCoordinate() {
        return this.coordinate;
    }

    /**
     * Returns the coordinate that the event was initiated from 
     * (the coordinate the entity was in when this event was created).
     * @return initiating coordinate
     */
    public Coordinate getInitialCoordinate() {
        return this.entity.getCoordinate();
    }

    /**
     * Returns the entity that initiated the event.
     * @return initiating entity
     */
    public Entity getEntity() {
        return this.entity;
    }

    /**
     * Returns the string representation of the Event.
     * @return string form of the event
     */
    @Override
    public abstract String toString();

}
