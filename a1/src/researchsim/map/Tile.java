package researchsim.map;

import researchsim.entities.Entity;
import researchsim.util.NoSuchEntityException;

/**
 * A tile on the scenario map that entities' items operate on.
 */
public class Tile {

    /** The type of the tile */
    private TileType type;
    /** The entity in the tile */
    private Entity entity;

    /**
     * Creates a new tile with a given type. Every new tile is initialised as unoccupied (empty).
     * @param type tile type
     */
    public Tile(TileType type) {
        this.type = type;
    }

    /**
     * Returns the type of the tile.
     * @return tile type
     */
    public TileType getType() {
        return this.type;
    }

    /**
     * Returns the contents of the tile.
     * @return tile contents
     * @throws NoSuchEntityException if the tile is empty
     */
    public Entity getContents() throws NoSuchEntityException {
        if (this.hasContents()) {
            return this.entity;
        } else {
            throw new NoSuchEntityException();
        }
    }

    /**
     * Updates the contents of the tile.
     * @param item new tile contents
     */
    public void setContents(Entity item) {
        this.entity = item;
    }

    /**
     *Checks if the tile is currently occupied.
     * @return true if occupied (has contents), else false
     */
    public boolean hasContents() {
        return (this.entity != null);
    }

}
