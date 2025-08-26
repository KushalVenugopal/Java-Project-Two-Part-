package researchsim.entities;

import researchsim.map.Coordinate;
import researchsim.map.TileType;

import static researchsim.map.TileType.LAND;
import static researchsim.map.TileType.OCEAN;

/**
 * Fauna is all the animal life present in a particular region or time.
 */
public class Fauna extends Entity {

    /** The size associated with the entity. */
    private Size size;
    /** The coordinate associated with the entity. */
    private Coordinate coordinate;
    /** The habitat associated with the entity. */
    private TileType habitat;

    /**
     * Creates a fauna (Animal) with a given size, coordinate and habitat.
     * @param size size associated with the animal
     * @param coordinate coordinate associated with the animal
     * @param habitat habitat tiles associated with the animal
     */
    public Fauna(Size size, Coordinate coordinate, TileType habitat) {
        super(size, coordinate);
        this.size = size;
        this.coordinate = coordinate;
        
        if (habitat == TileType.LAND || habitat == TileType.OCEAN) {
            this.habitat = habitat;
        } else {
            throw new IllegalArgumentException();
        }
        
        
        
    }

    /**
     * Returns the animal's habitat.
     * @return animal's habitat
     */
    public TileType getHabitat() {
        return this.habitat;
    }

    /**
     * Returns the human-readable name of this animal. 
     * The name is determined by the following table.
     * Human-readable names
     *              Habitat
     *              LAND      OCEAN
     * Size SMALL   Mouse     Crab
     *      MEDIUM  Dog       Fish
     *      LARGE   Horse     Shark
     *      GIANT   Elephant  Whale
     * e.g. if this animal is MEDIUM in size and has a habitat of LAND then its name would be "Dog"
     * @return human-readable name
     */
    @Override
    public String getName() {
        if (this.habitat == LAND) {
            switch (this.size) {
                case SMALL:
                    return "Mouse";
                case MEDIUM:
                    return "Dog";
                case LARGE:
                    return "Horse";
                case GIANT:
                    return "Elephant";
                default:
                    return null;
            }
        } else if (this.habitat == OCEAN) {
            switch (this.size) {
                case SMALL:
                    return "Crab";
                case MEDIUM:
                    return "Fish";
                case LARGE:
                    return "Shark";
                case GIANT:
                    return "Whale";
                default:
                    return null;
            }
        }
        return null;
    }

    /**
     * Returns the human-readable string representation of this animal.
     * The format of the string to return is:
     *
     * name [Fauna] at coordinate [habitat]
     * Where:
     * name is the animal's human-readable name according to getName()
     * coordinate is the animal's associated coordinate in human-readable form
     * habitat is the animal's associated habitat
     * For example:
     * Dog [Fauna] at (2,5) [LAND]
     * @return human-readable string representation of this animal
     */
    @Override
    public String toString() {
        String entityDetails = super.toString();
        String habitat = this.habitat.toString();

        return entityDetails + " [" + habitat + "]";
    }

}
