package researchsim.logging;

import researchsim.entities.Entity;
import researchsim.map.Coordinate;

/**
 * The movement of an entity from one coordinate to another (new) coordinate.
 */
public class MoveEvent extends Event {

    /** The entity involved in the move event. */
    private Entity entity;
    /** The target coordinate of the event. */
    private Coordinate coordinate;
    /** The details of the entity in string representation. */
    private String entityDetails;

    /**
     * Creates a new move event. 
     * This is an event where an entity moves to another coordinate.
     * @param entity the entity that is moving
     * @param coordinate the coordinate that the entity is moving to
     */
    public MoveEvent(Entity entity, Coordinate coordinate) {
        super(entity, coordinate);
        this.entity = entity;
        this.coordinate = coordinate;
        this.entityDetails = this.entity.toString();
    }

    /**
     * Returns the string representation of the move event.
     * The format of the string to return is:
     *
     *  entity
     *  MOVED TO newCoordinate
     *  -----
     * Where:
     * entity is the toString() of the entity that has moved
     * newCoordinate is the new coordinate of the above-mentioned entity
     * IMPORTANT: The coordinate in the entity string should be the coordinate 
     * that the entity was in when the event occurred and NOT its current coordinate.
     *
     * Each entry should be separated by a system-dependent line separator.
     *
     * For example:
     *
     *  Dog [Fauna] at (1,3) [LAND]
     *  MOVED TO (2,4)
     *  -----
     * @return human-readable string representation of this move event
     */
    @Override
    public String toString() {

        String newCoordinate = this.getCoordinate().toString();

        return this.entityDetails + System.lineSeparator()
                + "MOVED TO " + newCoordinate + System.lineSeparator()
                + "-----";
    }

}
