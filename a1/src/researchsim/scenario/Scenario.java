package researchsim.scenario;

import researchsim.map.Tile;

/**
 * The scenario is the overriding class of the simulation. 
 * It is similar to a level in a video game.
 */
public class Scenario {

    /** The minimum dimensions of the map grid. The value of this constant is 5 */
    public static final int MIN_SIZE = 5;
    /** The maximum dimensions of the map grid. The value of this constant is 15 */
    public static final int MAX_SIZE = 15;
    /** Maximum number of tiles that the grid contains. The value of this constant is 225 */
    public static final int MAX_TILES = 225;

    /** The name of the Scenario. */
    private String name;
    /** The width of the map grid of the Scenario. */
    private int width;
    /** The height of the map grid of the Scenario. */
    private int height;
    /** The map grid of the Scenario. */
    private Tile[] tiles;

    /**
     * Creates a new Scenario with a given name, width, and height. 
     * A one dimensional (1D) array of tiles is created as the board with the given 
     * width and height.
     * @param name scenario name
     * @param width width of the board
     * @param height height of the board
     * @throws IllegalArgumentException if width < 5 or width > 15 or 
     *                                     height < 5 or height > 15 or 
     *                                     name is null
     */
    public Scenario(String name, int width, int height) throws IllegalArgumentException {
        if (width < MIN_SIZE || width > MAX_SIZE || height < MIN_SIZE || height > MAX_SIZE
            || name == null) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.width = width;
        this.height = height;
        this.tiles = new Tile[(this.width * this.height)];
    }

    /**
     * Returns the name of the scenario.
     * @return scenario name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the map grid for this scenario.
     * Adding or removing elements from the returned array should not affect the original array.
     * @return map grid
     */
    public Tile[] getMapGrid() {
        Tile[] copyOfTileGrid = new Tile[this.tiles.length];
        for (int i = 0; i < this.tiles.length; i++) {
            copyOfTileGrid[i] = this.tiles[i];
        }
        
        return copyOfTileGrid;
    }

    /**
     * Updates the map grid for this scenario.
     * Adding or removing elements from the array that was passed 
     * should not affect the class instance array.
     * @param map the new map
     */
    public void setMapGrid(Tile[] map) {
        for (int i = 0; i < map.length; i++) {
            this.tiles[i] = map[i];
        }
    }

    /**
     * Returns the width of the map for this scenario.
     * @return map width
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Returns the height of the map for this scenario.
     * @return map height
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Returns the size of the map in the scenario.
     * The size of a map is the total number of tiles in the Tile array.
     * @return map size
     */
    public int getSize() {
        return this.width * this.height;
    }

    /**
     * Returns the human-readable string representation of this scenario.
     * The format of the string to return is:
     *
     *      (name)
     *      Width: (width), Height: (height)
     *      Entities: (entities)
     *
     * Where:
     * (name) is the scenario's name
     * (width) is the scenario's width
     * (height) is the scenario's height
     * (entities) is the number of entities currently on the map in the scenario
     * For example:
     *      Beach retreat
     *      Width: 6, Height: 5
     *      Entities: 4
     * @return human-readable string representation of this scenario
     */
    public String toString() {
        String width = Integer.toString(this.width);
        String height = Integer.toString(this.height);

        int tileCount = 0;
        for (Tile thisTile : this.tiles) {
            if (thisTile.hasContents()) {
                tileCount++;
            }
        }
        String numberOfEntities = Integer.toString(tileCount);

        return this.name + System.lineSeparator()
                + "Width: " + width + ", Height: " + height + System.lineSeparator()
                + "Entities: " + numberOfEntities;
    }

}
