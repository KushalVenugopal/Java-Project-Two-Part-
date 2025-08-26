package researchsim.entities;

import researchsim.logging.CollectEvent;
import researchsim.logging.Logger;
import researchsim.logging.MoveEvent;
import researchsim.map.Coordinate;
import researchsim.map.Tile;
import researchsim.map.TileType;
import researchsim.scenario.AnimalController;
import researchsim.scenario.Scenario;
import researchsim.scenario.ScenarioManager;
import researchsim.util.Collectable;
import researchsim.util.CoordinateOutOfBoundsException;
import researchsim.util.Movable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * Fauna is all the animal life present in a particular region or time.
 * Fauna can move around the scenario and be collected by the {@link User}.
 * <p>
 * NOTE: Some methods in this class require interaction with the {@link ScenarioManager}. Only
 * interact with it when you need it.
 *
 */
public class Fauna extends Entity implements Movable, Collectable {

    /**
     * The habitat associated with the animal.
     * That is, what tiles an animal can exist in.
     */
    private final TileType habitat;

    /**
     * Creates a fauna (Animal) with a given size, coordinate and habitat.
     *
     * @param size       size associated with the animal
     * @param coordinate coordinate associated with the animal
     * @param habitat    habitat tiles associated with the animal
     * @throws IllegalArgumentException if habitat is not {@link TileType#LAND} or
     *                                  {@link TileType#OCEAN}
     */
    public Fauna(Size size, Coordinate coordinate, TileType habitat)
        throws IllegalArgumentException {
        super(size, coordinate);
        if (habitat != TileType.LAND && habitat != TileType.OCEAN) {
            throw new IllegalArgumentException("Animal was created with a bad habitat: " + habitat);
        }
        this.habitat = habitat;
    }

    /**
     * Returns the animal's habitat.
     *
     * @return animal's habitat
     */
    public TileType getHabitat() {
        return habitat;
    }

    /**
     * Returns the human-readable name of this animal.
     * The name is determined by the following table.
     * <p>
     * <table border="1">
     *     <caption>Human-readable names</caption>
     *     <tr>
     *         <td rowspan="2" colspan="2" style="background-color:#808080">&nbsp;</td>
     *         <td colspan="3">Habitat</td>
     *     </tr>
     *     <tr>
     *         <td>LAND</td>
     *         <td>OCEAN</td>
     *     </tr>
     *     <tr>
     *         <td rowspan="4">Size</td>
     *         <td>SMALL</td>
     *         <td>Mouse</td>
     *         <td>Crab</td>
     *     </tr>
     *     <tr>
     *         <td>MEDIUM</td>
     *         <td>Dog</td>
     *         <td>Fish</td>
     *     </tr>
     *     <tr>
     *         <td>LARGE</td>
     *         <td>Horse</td>
     *         <td>Shark</td>
     *     </tr>
     *     <tr>
     *         <td>GIANT</td>
     *         <td>Elephant</td>
     *         <td>Whale</td>
     *     </tr>
     * </table>
     * <p>
     * e.g. if this animal is {@code MEDIUM} in size and has a habitat of {@code LAND} then its
     * name would be {@code "Dog"}
     *
     * @return human-readable name
     */
    @Override
    public String getName() {
        String name;
        switch (getSize()) {
            case SMALL:
                name = habitat == TileType.LAND ? "Mouse" : "Crab";
                break;
            case MEDIUM:
                name = habitat == TileType.LAND ? "Dog" : "Fish";
                break;
            case LARGE:
                name = habitat == TileType.LAND ? "Horse" : "Shark";
                break;
            case GIANT:
            default:
                name = habitat == TileType.LAND ? "Elephant" : "Whale";
        }
        return name;
    }

    /**
     * Returns the machine-readable string representation of this animal.
     * The format of the string to return is
     *
     * Fauna-size-coordinate-habitat
     * Where:
     * size is the animal's associated size
     * coordinate is the encoding of the animal's associated coordinate
     * habitat is the animal's associated habitat
     * For example:
     * Fauna-SMALL-4,6-LAND
     * @return encoded string representation of this animal
     */
    @Override
    public String encode() {
        String className = this.getClass().getSimpleName();
        String size = this.getSize().toString();
        String coordinate = this.getCoordinate().encode();
        String habitat = this.getHabitat().encode();

        return className + "-" + size + "-" + coordinate + "-" + habitat;
    }

    /**
     * Returns the hash code of this animal.
     * Two animals that are equal according to the equals(Object) method should 
     * have the same hash code.
     * @return hash code of this animal.
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.getSize(), this.getCoordinate(), this.getHabitat());
    }

    /**
     * Returns true if and only if this animal is equal to the other given object.
     * For two animals to be equal, they must have the same size, coordinate and habitat.
     * @param other - the reference object with which to compare
     * @return true if this animal is the same as the other argument; false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (this.getClass().equals(other.getClass())) {
            return this.hashCode() == other.hashCode();
        }
        return false;
    }

    /**
     * Returns the human-readable string representation of this animal.
     * <p>
     * The format of the string to return is:
     * <pre>name [Fauna] at coordinate [habitat]</pre>
     * Where:
     * <ul>
     *   <li>{@code name} is the animal's human-readable name according to {@link #getName()}</li>
     *   <li>{@code coordinate} is the animal's associated coordinate in human-readable form</li>
     *   <li>{@code habitat} is the animal's associated habitat</li>
     *
     * </ul>
     * For example:
     *
     * <pre>Dog [Fauna] at (2,5) [LAND]</pre>
     *
     * @return human-readable string representation of this animal
     */
    @Override
    public String toString() {
        return String.format("%s [%s]",
            super.toString(),
            this.habitat);
    }

    /**
     * Returns a List of all the possible coordinates that this animal can move to.
     * The possible coordinates that this animal can move to are defined as:
     * Any Coordinate in Movable.checkRange(int, Coordinate) 
     * (checkRange(move distance, current coordinate)) that this animal can move 
     * to (See canMove(Coordinate)).
     * Any CoordinateOutOfBoundsException's thrown by canMove(Coordinate) are squashed.
     *
     * The order of the returned coordinates does not matter.
     * @return list of possible movements
     */
    public List<Coordinate> getPossibleMoves() {
        int distance = this.getSize().moveDistance;
        
        List<Coordinate> possibleMoves = new ArrayList<>();
        List<Coordinate> range = checkRange(distance, this.getCoordinate());
        
        try {
            for (Coordinate destination : range) {
                if (this.canMove(destination)) {
                    possibleMoves.add(destination);
                }
            }
        } catch (CoordinateOutOfBoundsException e) {
            //Squash the exception
        }
        return possibleMoves;
    }

    /**
     * Moves the animal to the new coordinate.
     * The Tile that the animal moves to should now be occupied by this animal.
     *
     * The tile that the animal moves from (the existing coordinate) should now have no occupant.
     *
     * A MoveEvent should be created and added to the current scenario logger.
     * @param coordinate The new coordinate to move to
     */
    public void move(Coordinate coordinate) {
        Scenario currentScenario = ScenarioManager.getInstance().getScenario();
        Tile[] mapGrid = currentScenario.getMapGrid();
        Tile destinationTile = mapGrid[coordinate.getIndex()];
        Tile currentTile = mapGrid[this.getCoordinate().getIndex()];

        destinationTile.setContents(this);
        currentTile.setContents(null);
        
        Logger currentLog = ScenarioManager.getInstance().getScenario().getLog();
        MoveEvent moveEvent = new MoveEvent(this, coordinate);
        currentLog.add(moveEvent);
    }

    /**
     * Determines if the animal can move to the new coordinate.
     * An animal can move to the new coordinate if ALL of the following conditions are satisfied:
     *
     * The new coordinate must be different from the current coordinate.
     * The coordinate given is on the current scenario map (See ScenarioManager).
     * The distance from the given coordinate to the current coordinate is not greater 
     * than the distance this animal can move (Size.moveDistance)
     * If the animal's habitat is OCEAN then the tile at the coordinate must be OCEAN
     * If the animal's habitat is LAND then the tile at the coordinate must NOT be OCEAN
     * The tile at the coordinate is not already occupied
     * The animal has an unimpeded path (meaning all the above conditions are true) for each 
     * tile it must traverse to reach the destination coordinate
     * The animal can only turn once.
     * i.e. can not move diagonally but rather n tiles in the horizontal plane followed by m 
     * tiles in the vertical plane (or vice versa). Similar to how a knight moves in chess.
     *
     * For example:
     * If the animal wants to move from (0,0) to (2,1) on the following encoded map.
     *
     *  LLL
     *  LSL
     *  LLL
     *
     * (The above map is not possible to be created normally as the minimum dimensions are 5 x 5)
     * It would have to be able to move to all the following coordinates:
     * [(1,0),(2,0),(2,1)]
     * OR
     * [(0,1),(1,1),(2,1)]
     * @param coordinate - The new coordinate
     * @return true if the above conditions are satisfied else false
     * @throws CoordinateOutOfBoundsException - if the coordinate given is out of bounds
     */
    public boolean canMove(Coordinate coordinate) throws CoordinateOutOfBoundsException {
        
        int thisX = this.getCoordinate().getX();
        int thisY = this.getCoordinate().getY();
        int newX = coordinate.getX();
        int newY = coordinate.getY();
        int pathNotClear = 0;

        Scenario currentScenario = ScenarioManager.getInstance().getScenario();
        Tile[] scenarioMap = currentScenario.getMapGrid();
        
        for (int i = Integer.min(thisX, newX); i < Integer.max(thisX, newX); i++) {
            for (int j = Integer.min(thisY, newY); j < Integer.max(thisY, newY); j++) {
                Coordinate coordinateOnPath = new Coordinate(i, j);
                //The new coordinate must be different from the current coordinate.
                if (coordinate.equals(this.getCoordinate())) {
                    pathNotClear++;
                }

                //The coordinate given is on the current scenario map (See ScenarioManager).
                int index = coordinateOnPath.getIndex();
                if (index > (scenarioMap.length - 1)) {
                    throw new CoordinateOutOfBoundsException();
                }

                //The distance from the given coordinate to the current coordinate is not greater 
                // than the distance this animal can move (Size.moveDistance)
                int moveDistance = this.getSize().moveDistance;
                Coordinate distanceCoordinate = this.getCoordinate().distance(coordinateOnPath);
                int distance = distanceCoordinate.getAbsX() + distanceCoordinate.getAbsY();
                if (distance > moveDistance) {
                    pathNotClear++;
                }

                //If the animal's habitat is OCEAN then the tile at the coordinate must be OCEAN
                TileType habitat = this.getHabitat();

                if (habitat.equals(TileType.OCEAN)) {
                    if (!scenarioMap[index].getType().equals(TileType.OCEAN)) {
                        pathNotClear++;
                    }
                }

                if (habitat.equals(TileType.LAND)) {
                    if (scenarioMap[index].getType().equals(TileType.OCEAN)) {
                        pathNotClear++;
                    }
                }
                //The tile at the coordinate is not already occupied
                if (scenarioMap[index].hasContents()) {
                    pathNotClear++;
                }
            }
        }

        return pathNotClear == 0;

    }

    /**
     * A User interacts and collects this animal.
     * Upon collection the following should occur:
     * A CollectEvent should be created with the animal and coordinate.
     * The Tile that the animal was occupying should now be unoccupied (empty).
     * The animal should be removed from the current scenario's animal controller.
     * The given user will gain a number of points for collecting this animal. 
     * This value is determined by the animals size.
     * @param user - the user that collects the entity.
     * @return points earned
     */
    public int collect(User user) {
        CollectEvent collectEvent = new CollectEvent(user, this);
        int wasHere = this.getCoordinate().getIndex();
        
        Scenario currentScenario = ScenarioManager.getInstance().getScenario();
        Tile[] mapGrid = currentScenario.getMapGrid();
        
        mapGrid[wasHere].setContents(null);

        AnimalController animalController = currentScenario.getController();
        animalController.removeAnimal(this);
        
        Logger log = currentScenario.getLog();
        log.add(collectEvent);
        
        return this.getSize().points;
    }
}
