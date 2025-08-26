package researchsim.entities;

import researchsim.map.Coordinate;

/**
 * Flora is all the plant life present in a particular region or time, 
 * generally the naturally occurring (indigenous) native plants.
 */
public class Flora extends Entity {

    /** The size associated with the entity. */
    private Size size;

    /** The coordinate associated with the entity. */
    private Coordinate coordinate;

    /**
     * Creates a flora (plant) with a given size and coordinate.
     * @param size size associated with the plant
     * @param coordinate coordinate associated with the plant
     */
    public Flora(Size size, Coordinate coordinate) {
        super(size, coordinate);
    }

    /**
     * Returns the human-readable name of this plant. The name is determined by the following table.
     * Human-readable names
     * SMALL    Flower
     * MEDIUM   Shrub
     * LARGE    Sapling
     * GIANT    Tree
     * @return human-readable name
     */
    public String getName() {
        switch (this.size) {
            case SMALL:
                return "Flower";
            case MEDIUM:
                return "Shrub";
            case LARGE:
                return "Sapling";
            case GIANT:
                return "Tree";
            default:
                return null;
        }
    }

}
