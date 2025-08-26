package researchsim.entities;

import researchsim.map.Coordinate;

/**
 * An entity is an item that can exist as an inhabitant of a tile. 
 * They will always have an associated size and coordinate. 
 * This governs the key attributes and methods of every entity on the Scenario grid.
 */
public abstract class Entity {

    /** The size associated with the entity. */
    private Size size;
    /** The coordinate associated with the entity. */
    private Coordinate coordinate;

    /**
     * Creates an entity with a given size and coordinate.
     * @param size size associated with the entity
     * @param coordinate coordinate associated with the entity
     */
    public Entity(Size size, Coordinate coordinate) {
        this.size = size;
        this.coordinate = coordinate;
    }

    /**
     * Returns this entity's size.
     * @return associated size
     */
    public Size getSize() {
        return this.size;
    }

    /**
     * Returns this entity's scenario grid coordinate.
     * @return associated coordinate
     */
    public Coordinate getCoordinate() {
        return this.coordinate;
    }

    /**
     * Updates this entity's scenario grid coordinate.
     * @param coordinate the new coordinate
     */
    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    /**
     * Returns the human-readable name of this entity.
     * @return readable name
     */
    public abstract String getName();

    /**
     * Returns the human-readable string representation of this Entity.
     * The format of the string to return is:
     *
     * name [EntityClass] at coordinate
     * Where:
     * EntityClass is the entity's instance class simple name (see Object.getClass() )
     * name is the entity's human-readable name according to the 
     * extended class implementation of getName()
     * coordinate is the entity's associated coordinate in human-readable form
     * For example:
     * Fish [Fauna] at (1,3)
     * OR
     * Flower [Flora] at (6,4)
     * @return human-readable string representation of this Entity
     */
    @Override
    public String toString() {
        String coordinate = this.getCoordinate().toString();
        String className = this.getClass().getSimpleName();
        String name = this.getName();

        return name + " [" + className + "] at " + coordinate;
    }

}
