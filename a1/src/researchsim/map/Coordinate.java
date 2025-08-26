package researchsim.map;

import researchsim.scenario.Scenario;
import researchsim.scenario.ScenarioManager;

/**
 * A coordinate is the X and Y positions on a graphical map.
 * OR
 * The index of a Tile in the scenario tile map.
 * A coordinate is similar to a point on the cartesian plane.
 */
public class Coordinate {

    /** The X coordinate of a tile in the scenario. */
    private int xcoord;
    /** The Y coordinate of a tile in the scenario. */
    private int ycoord;
    /** The numbered index of a tile in the scenario. */
    private int index;

    /**
     * Creates a new coordinate at the top left position (0,0), index 0 (zero).
     */
    public Coordinate() {
        this.xcoord = 0;
        this.ycoord = 0;
        this.index = 0;
    }

    /**
     * Creates a new coordinate at the specified (x,y) position.
     * @param xcoord horizontal position
     * @param ycoord vertical position
     */
    public Coordinate(int xcoord, int ycoord) {
        this.xcoord = xcoord;
        this.ycoord = ycoord;
    }

    /**
     * Creates a new coordinate at the specified index.
     * @param index index in the tile grid
     */
    public Coordinate(int index) {
        this.index = index;
    }

    /**
     * The position in the Horizontal plane (Left-Right)
     * @return the horizontal position
     */
    public int getX() {
        return this.xcoord;
    }

    /**
     * The position in the Vertical plane (Up-Down)
     * @return the vertical position
     */
    public int getY() {
        return this.ycoord;
    }

    /**
     * The index in the tile grid of this coordinate.
     * @return the grid index
     */
    public int getIndex() {
        return this.index;
    }

    /**
     * Determines if the coordinate in the bounds of the current scenario map
     * @return true, if 0 ≤ coordinate's x position < current scenarios' width AND 
     *         0 ≤ coordinate's y position < current scenarios' height else, false
     */
    public boolean isInBounds() {
        ScenarioManager currentManager = ScenarioManager.getInstance();
        Scenario currentScenario = currentManager.getScenario();
        int width = currentScenario.getWidth();
        int height = currentScenario.getHeight();

        return (this.xcoord >= 0 && this.xcoord < width
                && this.ycoord >= 0 && this.ycoord < height);
    }

    /**
     * Utility method to convert an (x,y) integer pair to an array index location.
     * @param xcoord the x portion of a coordinate
     * @param ycoord the y portion of a coordinate
     * @return the converted index
     */
    public static int convert(int xcoord, int ycoord) {
        ScenarioManager currentManager = ScenarioManager.getInstance();
        Scenario currentScenario = currentManager.getScenario();
        int width = currentScenario.getWidth();

        return xcoord + (ycoord * width);
    }

    /**
     * Returns the human-readable string representation of this Coordinate.
     * The format of the string to return is:
     * (x,y)
     * 
     * Where:
     * x is the position in the Horizontal plane (Left-Right)
     * y is the position in the Vertical plane (Up-Down)
     * 
     * For example:
     * (1,3)
     * @return human-readable string representation of this Coordinate.
     */
    @Override
    public String toString() {
        return "(" + this.xcoord + "," + this.ycoord + ")";
    }

}