package researchsim.entities;

import researchsim.logging.MoveEvent;
import researchsim.map.Coordinate;
import researchsim.map.Tile;
import researchsim.map.TileType;
import researchsim.scenario.Scenario;
import researchsim.scenario.ScenarioManager;
import researchsim.util.CoordinateOutOfBoundsException;
import researchsim.util.Movable;
import researchsim.util.NoSuchEntityException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * User is the player controlled character in the simulation.
 * A user can {@code collect} any class that implements the {@link researchsim.util.Collectable}
 * interface.
 * <p>
 * NOTE: Some methods in this class require interaction with the {@link ScenarioManager}. Only
 * interact with it when you need it.
 *
 */
public class User extends Entity implements Movable {

    /**
     * Name of the user
     */
    private final String name;

    /**
     * Creates a user with a given coordinate and name.
     * A user a MEDIUM sized entity.
     * @param coordinate - coordinate associated with the user
     * @param name - the name of this user
     */
    public User(Coordinate coordinate, String name) {
        super(Size.MEDIUM, coordinate);
        this.name = name;
    }

    /**
     * Returns the name of this user.
     * @return human-readable name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the machine-readable string representation of this user.
     * The format of the string to return is
     *
     * User-coordinate-name
     * Where:
     * coordinate is the encoding of the user's associated coordinate
     * name is the user's name
     * For example:
     * User-3,5-Bob
     * @return encoded string representation of this user
     */
    @Override
    public String encode() {
        String className = this.getClass().getSimpleName();
        String name = this.getName();
        String coordinate = this.getCoordinate().encode();

        return className + "-" + coordinate + "-" + name;
    }

    /**
     * Returns the hash code of this user.
     * Two users that are equal according to the equals(Object) method should have the 
     * same hash code.
     * @return hash code of this user.
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.getName(), this.getCoordinate());
    }

    /**
     * Returns true if and only if this user is equal to the other given object.
     * For two users to be equal, they must have the same coordinate and name.
     * @param other - the reference object with which to compare
     * @return true if this user is the same as the other argument; false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (this.getClass().equals(other.getClass())) {
            return this.hashCode() == other.hashCode();
        }
        return false;
    }

    /**
     * Returns a List of all the possible coordinates that this user can move to.
     * The possible coordinates that this User can move to are defined as:
     * Any Coordinate in Movable.checkRange(int, Coordinate) 
     * (checkRange(move distance, current coordinate)) that this user can move to 
     * (See canMove(Coordinate)).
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
            // Squash the exception
        }
        return possibleMoves;
    }

    /**
     * Moves the user to the new coordinate.
     * The Tile that the user moves to should now be occupied by this user.
     * The tile that the user moves from (the existing coordinate) should now have no occupant.
     * A MoveEvent should be created with the animal and new coordinate.
     * If the new coordinate has an entity that implements Collectable then this entity 
     * should be collected with its implementation of collect(Coordinate).
     * The move event should be added to the log BEFORE calling collect(Coordinate).
     * Any exceptions that might be raised from collect(Coordinate) should be suppressed.
     * @param coordinate - The new coordinate to move to
     */
    public void move(Coordinate coordinate) {
        Scenario currentScenario = ScenarioManager.getInstance().getScenario();
        Tile[] mapGrid = currentScenario.getMapGrid();
        Tile destinationTile = mapGrid[coordinate.getIndex()];
        Tile currentTile = mapGrid[this.getCoordinate().getIndex()];

        destinationTile.setContents(this);
        currentTile.setContents(null);

        MoveEvent moveEvent = new MoveEvent(this, coordinate);
        currentScenario.getLog().add(moveEvent);
        Entity entityAtDestination;
        try {
            entityAtDestination = destinationTile.getContents();
            if (entityAtDestination.getClass().getSimpleName().equals("Fauna")) {
                ((Fauna) entityAtDestination).collect(this);
            } else if (entityAtDestination.getClass().getSimpleName().equals("Flora")) {
                ((Flora) entityAtDestination).collect(this);
            }
        } catch (Exception e) {
            // Squash the exception
        }
    }

    /**
     * Determines if the user can move to the specified coordinate.
     * A User can move to the new coordinate if ALL of the following conditions are satisfied:
     *
     * The new coordinate must be different from the current coordinate.
     * The coordinate given is on the scenario map.
     * The distance from the given coordinate to the current coordinate is not greater 
     * than four (4)
     * The tile at the coordinate is NOT OCEAN or MOUNTAIN
     * The entity has an unimpeded path (meaning all the above conditions are true) for 
     * each tile it must traverse to reach the destination coordinate
     * A user can only turn once, i.e. can not move diagonally but rather n tiles in the 
     * horizontal plane followed by m tiles in the vertical plane (or vice versa). 
     * Similar to how a knight moves in chess.
     *
     * For example:
     * If the user wants to move from (0,0) to (2,1) on the following encoded map.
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
     * @param coordinate - coordinate to check
     * @return true if the instance can move to the specified coordinate else false
     * @throws CoordinateOutOfBoundsException - if the coordinate given is out of bounds
     */
    public boolean canMove(Coordinate coordinate) throws CoordinateOutOfBoundsException {

        int thisX = this.getCoordinate().getX();
        int thisY = this.getCoordinate().getY();
        int newX = coordinate.getX();
        int newY = coordinate.getY();
        int pathNotClear = 0;

        for (int i = Integer.min(thisX, newX); i < Integer.max(thisX, newX); i++) {
            for (int j = Integer.min(thisY, newY); j < Integer.max(thisY, newY); j++) {
                Coordinate coordinateOnPath = new Coordinate(i, j);
                //The new coordinate must be different from the current coordinate.
                if (coordinateOnPath.equals(this.getCoordinate())) {
                    pathNotClear++;
                }

                //The coordinate given is on the current scenario map (See ScenarioManager).
                Scenario currentScenario = ScenarioManager.getInstance().getScenario();
                Tile[] scenarioMap = currentScenario.getMapGrid();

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

                //The tile at the coordinate is NOT OCEAN or MOUNTAIN
                TileType tileAtCoordinate = scenarioMap[index].getType();
                if (tileAtCoordinate.equals(TileType.OCEAN) 
                        || tileAtCoordinate.equals(TileType.MOUNTAIN)) {
                    pathNotClear++;
                }
            }
        }

        return pathNotClear == 0;
        
    }

    /**
     * Returns a List of all the possible coordinates that this user can collect from.
     * A user can only collect from its immediate neighbouring tiles (only 1 tile away) that:
     * Are in the bounds of the current scenario
     * Have contents (Tile.hasContents())
     * If the contents of that tile implement the Collectable interface
     * The User can collect from ANY TileType.
     *
     * The order of the returned coordinates does not matter.
     * @return list of possible collections
     */
    public List<Coordinate> getPossibleCollection() {
        List<Coordinate> possibleCollection = new ArrayList<>();
        Scenario currentScenario = ScenarioManager.getInstance().getScenario();
        Tile[] mapGrid = currentScenario.getMapGrid();
        int scenarioSize = currentScenario.getSize();

        List<Coordinate> range = checkRange(1, this.getCoordinate());
        
        try {
            for (Coordinate i : range) {
                if ((i.getIndex() <= scenarioSize)
                        && (mapGrid[i.getIndex()].hasContents())
                        && ((mapGrid[i.getIndex()
                        ].getContents().getClass().getSimpleName().equals("Fauna"))
                        || (mapGrid[i.getIndex()
                        ].getContents().getClass().getSimpleName().equals("Flora")))) {
                    possibleCollection.add(i);
                }
            }
        } catch (NoSuchEntityException e) {
            // Squash the exception
        }
        
        return possibleCollection;
    }

    /**
     * Collects an entity from the specified coordinate.
     * If the entity at the given coordinate does not implement the Collectable 
     * interface then no action is taken.
     *
     * This method should collect the entity even if the Coordinate is more than 
     * 1 tile away (getPossibleMoves()).
     * @param coordinate - the coordinate we are collecting from
     * @throws NoSuchEntityException - if the given coordinate is empty
     * @throws CoordinateOutOfBoundsException - if the given coordinate is not in the map bounds.
     */
    public void collect(Coordinate coordinate) 
            throws NoSuchEntityException, CoordinateOutOfBoundsException {
        Scenario currentScenario = ScenarioManager.getInstance().getScenario();
        Entity entityAtCoordinate = currentScenario.getMapGrid()[
                coordinate.getIndex()].getContents();
        if (entityAtCoordinate.getClass().getSimpleName().equals("Fauna")) {
            ((Fauna) entityAtCoordinate).collect(this);
        } else if (entityAtCoordinate.getClass().getSimpleName().equals("Flora")) {
            ((Flora) entityAtCoordinate).collect(this);
        }
    }

}
