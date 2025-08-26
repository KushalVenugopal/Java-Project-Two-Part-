package researchsim.map;

import researchsim.scenario.Scenario;
import researchsim.scenario.ScenarioManager;
import researchsim.util.BadSaveException;
import researchsim.util.Encodable;

import java.util.Objects;

/**
 * A coordinate is a representation of the  X and Y positions on a graphical map.<br>
 * This X, Y position can be used to calculate the index of a Tile in the scenario tile map
 * depending on the currently active scenario. <br>
 * The X and Y positions will not change but the index will depending on the current scenario.
 * <p>
 * A coordinate is similar to a point on the cartesian plane.
 * <p>
 * NOTE: Some methods in this class require interaction with the {@link ScenarioManager}. Only
 * interact with it when you need it.
 *
 */
public class Coordinate implements Encodable {

    /**
     * The position in the Horizontal plane (Left-Right).
     */
    private final int xcoord;

    /**
     * The position in the Vertical plane (Up-Down).
     */
    private final int ycoord;

    /**
     * Creates a new coordinate at the top left position (0,0), index 0 (zero).
     *
     */
    public Coordinate() {
        this(0, 0);
    }

    /**
     * Creates a new coordinate at the specified (x,y) position.
     *
     * @param xcoord horizontal position
     * @param ycoord vertical position
     */
    public Coordinate(int xcoord, int ycoord) {
        this.xcoord = xcoord;
        this.ycoord = ycoord;
    }

    /**
     * Creates a new coordinate at the specified index.
     *
     * @param index index in the tile grid
     */
    public Coordinate(int index) {
        int width = ScenarioManager.getInstance().getScenario().getWidth();
        this.xcoord = index % width;
        this.ycoord = index / width;
    }

    /**
     * The position in the Horizontal plane (Left-Right)
     *
     * @return the horizontal position
     */
    public int getX() {
        return xcoord;
    }

    /**
     * The position in the Horizontal plane (Left-Right) absolute value.
     * @return the absolute horizontal position
     */
    public int getAbsX() {
        return Math.abs(xcoord);
    }

    /**
     * The position in the Vertical plane (Up-Down)
     *
     * @return the vertical position
     */
    public int getY() {
        return ycoord;
    }

    /**
     * The position in the Vertical plane (Up-Down) absolute value.
     * @return the absolute vertical position
     */
    public int getAbsY() {
        return Math.abs(ycoord);
    }

    /**
     * The index in the tile grid of this coordinate.
     *
     * @return the grid index
     */
    public int getIndex() {
        return Coordinate.convert(xcoord, ycoord);
    }

    /**
     * Determines if the coordinate in the bounds of the current scenario map
     *
     * @return true, if 0 &le; coordinate's x position &lt; current scenarios' width AND 0 &le;
     * coordinate's y position &lt; current scenarios' height
     * else, false
     */
    public boolean isInBounds() {
        Scenario scenario = ScenarioManager.getInstance().getScenario();
        return xcoord < scenario.getWidth() && xcoord >= 0
            && ycoord < scenario.getHeight() && ycoord >= 0;
    }

    /**
     * Utility method to convert an (x,y) integer pair to an array index location.
     *
     * @param xcoord the x portion of a coordinate
     * @param ycoord the y portion of a coordinate
     * @return the converted index
     */
    public static int convert(int xcoord, int ycoord) {
        return xcoord + ycoord * ScenarioManager.getInstance().getScenario().getWidth();
    }

    /**
     * Returns a new Coordinate from the given encoded string.
     * The format of the string should match the encoded representation of a Coordinate,
     * as described in encode().
     *
     * The encoded string is invalid if any of the following conditions are true:
     *
     * The number of commas (,) detected was more/fewer than expected
     * The x component of the Coordinate can NOT be parsed as an Integer
     * The y component of the Coordinate can NOT be parsed as an Integer
     * @param encoded - the encoded coordinate string
     * @return decoded Coordinate
     * @throws BadSaveException - if the format of the given string is invalid 
     * according to the rules above
     */
    public static Coordinate decode(String encoded) throws BadSaveException {
        int x;
        int y;
        if (!(encoded.charAt(1) == ',')) {
            throw new BadSaveException();
        }
        
        String[] split = encoded.split(",");
        
        try {
            x = Integer.parseInt(split[0]);
            y = Integer.parseInt(split[1]);
        } catch (NumberFormatException e) {
            throw new BadSaveException();
        }
        
        return new Coordinate(x, y);
    }

    /**
     * Returns a special Coordinate pair showing the difference between the current instance 
     * and the other coordinate.
     * If the current coordinate was: (5,10) and the other coordinate was: (3,2) the resultant 
     * coordinate is: (-2, -8)
     *
     * This can be explicitly defined as:
     *      result X = other X - this X
     *      result Y = other Y - this Y
     * @param other - coordinate to compare
     * @return special difference Coordinate pair
     */
    public Coordinate distance(Coordinate other) {
        int otherX = other.getX();
        int otherY = other.getY();
        
        int newX = otherX - this.xcoord;
        int newY = otherY - this.ycoord;
        
        return new Coordinate(newX, newY);
    }

    /**
     * Translate the coordinate the given amount of tiles in the x and y direction.
     * For example:
     * new Coordinate(0,-1).translate(1,3) == new Coordinate(1,2)
     * @param x - translation in the x- axis
     * @param y - translation in the y- axis
     * @return new coordinate location
     */
    public Coordinate translate(int x, int y) {
        int newX = this.xcoord + x;
        int newY = this.ycoord + y;
        
        return new Coordinate(newX, newY);
    }

    /**
     * Returns the machine-readable string representation of this Coordinate.
     * The format of the string to return is
     *
     * x,y
     * Where:
     * x is the position in the Horizontal plane (Left-Right)
     * y is the position in the Vertical plane (Up-Down)
     * For example:
     * 1,3
     * @return encoded string representation of this Coordinate.
     */
    public String encode() {
        String x = Integer.toString(this.xcoord);
        String y = Integer.toString(this.ycoord);
        return x + "," + y;
    }

    /**
     * Returns the hash code of this coordinate.
     * Two coordinates that are equal according to the equals(Object) 
     * method should have the same hash code.
     * @return hash code of this coordinate.
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.xcoord, this.ycoord);
    }

    /**
     * Returns true if and only if this coordinate is equal to the other given coordinate.
     * For two coordinates to be equal, they must have the same x and y position.
     * @param other - the reference object with which to compare
     * @return true if this coordinate is the same as the other argument; false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }
        if (this.getClass().getName().equals(other.getClass().getName())) {
            return this.hashCode() == other.hashCode();
        }
        return false;
    }


    /**
     * Returns the human-readable string representation of this Coordinate.
     * <p>
     * The format of the string to return is:
     * <pre>(x,y)</pre>
     * Where:
     * <ul>
     *   <li>{@code x} is the position in the Horizontal plane (Left-Right)</li>
     *   <li>{@code y} is the position in the Vertical plane (Up-Down)</li>
     * </ul>
     * For example:
     *
     * <pre>(1,3)</pre>
     *
     * @return human-readable string representation of this Coordinate.
     */
    @Override
    public String toString() {
        return String.format("(%d,%d)",
            this.xcoord, this.ycoord);
    }
}
