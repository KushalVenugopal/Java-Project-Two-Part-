package researchsim.map;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import researchsim.scenario.Scenario;
import researchsim.scenario.ScenarioManager;
import researchsim.util.BadSaveException;
import researchsim.util.CoordinateOutOfBoundsException;

import java.util.Arrays;

import static org.junit.Assert.*;


public class CoordinateTest {

    private Coordinate coordinate11;
    private Coordinate coordinate11Dup;
    private Coordinate coordinate21;
    private Coordinate coordinateneg21;
    private Coordinate coordinate2neg1;
    private Coordinate coordinateneg12;
    
    private Coordinate coordinate33;
    private Coordinate coordinateneg33;
    private Coordinate coordinate2neg2;
    private Coordinate coordinateneg34;

    private Coordinate coordinate22;
    private Coordinate coordinate44;
    private Coordinate coordinate13;
    private Coordinate coordinate43;

    @Before
    public void setUp() throws Exception {
        coordinate11 = new Coordinate(1, 1);
        coordinate11Dup = new Coordinate(1, 1);
        coordinate21 = new Coordinate(2, 1);
        coordinateneg21 = new Coordinate(-2, -1);
        
        coordinate2neg1 = new Coordinate(2, -1);
        coordinateneg12 = new Coordinate(-1, 2);

        coordinate33 = new Coordinate(3, 3);
        coordinateneg33 = new Coordinate(-3, -3);
        coordinate2neg2 = new Coordinate(2, -2);
        coordinateneg34 = new Coordinate(-3, 4);

        coordinate22 = new Coordinate(2, 2);
        coordinate44 = new Coordinate(4, 4);
        coordinate13 = new Coordinate(1, 3);
        coordinate43 = new Coordinate(4, 3);
        
        
    }

    @After
    public void tearDown() throws Exception {
        ScenarioManager.getInstance().reset();
    }

    @Test
    public void testDefaultConstructor() {
        Coordinate origin = new Coordinate();
        assertEquals("Incorrect value was returned.", 0, origin.getX());
        assertEquals("Incorrect value was returned.", 0, origin.getY());
    }

    @Test
    public void testIndexConstructor() throws BadSaveException {
        createSafeTestScenario("testIndexConstructor", 5, 5);
        Coordinate origin = new Coordinate(12);
        assertEquals("Incorrect value was returned.", 2, origin.getX());
        assertEquals("Incorrect value was returned.", 2, origin.getY());
    }

    @Test
    public void testGetX() {
        assertEquals("Incorrect value was returned.", 1, coordinate11.getX());
        assertEquals("Incorrect value was returned.", -2, coordinateneg21.getX());

    }

    @Test
    public void testGetAbsX() {
        assertEquals("Incorrect value was returned.", 1, coordinate11.getAbsX());
        assertEquals("Incorrect value was returned.", 2, coordinateneg21.getAbsX());
    }

    @Test
    public void testGetY() {
        assertEquals("Incorrect value was returned.", 1, coordinate11.getY());
        assertEquals("Incorrect value was returned.", -1, coordinateneg21.getY());
    }

    @Test
    public void testGetAbsY() {
        assertEquals("Incorrect value was returned.", 1, coordinate11.getAbsY());
        assertEquals("Incorrect value was returned.", 1, coordinateneg21.getAbsY());
    }

    @Test
    public void testGetIndex() throws BadSaveException {
        createSafeTestScenario("testGetIndex", 5, 5);
        assertEquals("Incorrect value was returned.",
            6, coordinate11.getIndex());
        assertEquals("Incorrect value was returned.",
            7, coordinate21.getIndex());
        assertEquals("Incorrect value was returned.",
            -7, coordinateneg21.getIndex());
    }

    @Test
    public void testIsInBounds() throws BadSaveException {
        createSafeTestScenario("testIsInBounds", 10, 10);
        assertTrue("Incorrect value was returned.", coordinate11.isInBounds());
        assertFalse("Incorrect value was returned.", coordinateneg21.isInBounds());
    }

    @Test
    public void testConvert() throws BadSaveException {
        createSafeTestScenario("testConvert", 10, 10);
        assertEquals("Incorrect value was returned.",
            55, Coordinate.convert(5, 5));
        createSafeTestScenario("testConvert2", 5, 7);
        assertEquals("Incorrect value was returned.",
            30, Coordinate.convert(5, 5));
    }
    
    @Test
    public void decodeTest() throws BadSaveException {
        assertEquals("Incorrect decoding", coordinate11, Coordinate.decode("1,1"));
        assertEquals("Incorrect decoding", coordinate2neg1, Coordinate.decode("2,-1"));
        assertEquals("Incorrect decoding", coordinateneg12, Coordinate.decode("-1,2"));
        assertEquals("Incorrect decoding", coordinateneg21, Coordinate.decode("-2,-1"));

        assertNotEquals("Incorrect decoding", coordinate11, Coordinate.decode("2,1"));
        assertNotEquals("Incorrect decoding", coordinate2neg1, Coordinate.decode("2,1"));
        assertNotEquals("Incorrect decoding", coordinateneg12, Coordinate.decode("2,2"));
        assertNotEquals("Incorrect decoding", coordinateneg21, Coordinate.decode("-2,3"));
    }

    @Test
    public void distanceTest() {
        assertEquals("Incorrect distance", coordinate22, coordinate11.distance(coordinate33));
        assertEquals("Incorrect decoding", coordinate44, coordinate11.distance(coordinateneg33));
        assertEquals("Incorrect decoding", coordinate13, coordinate11.distance(coordinate2neg2));
        assertEquals("Incorrect decoding", coordinate43, coordinate11.distance(coordinateneg34));

        assertNotEquals("Incorrect distance", coordinate22, coordinate11.distance(coordinateneg33));
        assertNotEquals("Incorrect decoding", coordinate44, coordinate11.distance(coordinateneg34));
        assertNotEquals("Incorrect decoding", coordinate13, coordinate11.distance(coordinateneg33));
        assertNotEquals("Incorrect decoding", coordinate43, coordinate11.distance(coordinate2neg2));
    }

    @Test
    public void translateTest() {
        assertEquals("Incorrect translation", new Coordinate(2, 2), coordinate11.translate(1, 1));
        assertEquals("Incorrect translation", new Coordinate(3, 0), coordinate11.translate(2, -1));
        assertEquals("Incorrect translation", new Coordinate(-1, -1), coordinate11.translate(-2, -2));
    }

    @Test
    public void encodeTest() {
        assertEquals("Incorrect encoding", "1,1", new Coordinate(1, 1).encode());
        assertEquals("Incorrect encoding", "2,-1", new Coordinate(2, -1).encode());
        assertEquals("Incorrect encoding", "-2,-2", new Coordinate(-2, -2).encode());
    }

    @Test
    public void equalsTest() {
        assertEquals("Not equal", new Coordinate(1, 1), new Coordinate(1, 1));
        assertNotEquals("Not equal", new Coordinate(2, -1), new Coordinate(2, 1));
        assertEquals("Not equal", new Coordinate(-2, -1), new Coordinate(-2, -1));
        assertNotEquals("Not equal", new Coordinate(-2, -1), new Coordinate(-2, 1));
    }

    @Test
    public void testToString() {
        assertEquals("Incorrect value was returned.",
            "(1,1)", coordinate11.toString());
        assertEquals("Incorrect value was returned.",
            "(0,0)", new Coordinate().toString());
        assertEquals("Incorrect value was returned.",
            "(-2,-1)", coordinateneg21.toString());
    }

    /**
     * Creates a new scenario and adds it to the scenario manager.
     * The scenario created has a 5x5 map of LAND. A Seed of 0.
     *
     * @param name of the scenario
     * @return generated scenario
     * @see #createSafeTestScenario(String, TileType[])
     */
    public static Scenario createSafeTestScenario(String name) throws BadSaveException {
        return createSafeTestScenario(name, new TileType[] {
            TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND,
            TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND,
            TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND,
            TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND,
            TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND, TileType.LAND
        });
    }

    /**
     * Creates a new scenario and adds it to the scenario manager.
     * The scenario created has a 5x5 map with the array of tiles based on the array provided. A
     * Seed of 0.
     *
     * @param name  of the scenario
     * @param tiles the map of the scenario
     * @return generated scenario
     * @see #createSafeTestScenario(String, TileType[], int, int)
     */
    public static Scenario createSafeTestScenario(String name, TileType[] tiles) throws BadSaveException {
        return createSafeTestScenario(name, tiles, 5, 5);
    }

    /**
     * Creates a new scenario and adds it to the scenario manager.
     * The scenario created has an n x m map with the array of LAND tiles. A
     * Seed of 0.
     *
     * @param name  of the scenario
     * @param width  the width of the scenario
     * @param height the height of the scenario
     * @return generated scenario
     * @see #createSafeTestScenario(String, TileType[], int, int)
     */
    public static Scenario createSafeTestScenario(String name, int width, int height) throws BadSaveException {
        int size = width * height;
        TileType[] tiles = new TileType[size];
        Arrays.fill(tiles,0,size,TileType.LAND);
        return createSafeTestScenario(name, tiles, width, height);
    }

    /**
     * Creates a new scenario and adds it to the scenario manager.
     * The scenario created has a n x m map with the array of tiles based on the array provided. A
     * Seed of 0.
     *
     * @param name   of the scenario
     * @param tiles  the map of the scenario
     * @param width  the width of the scenario
     * @param height the height of the scenario
     * @return generated scenario
     */
    public static Scenario createSafeTestScenario(String name, TileType[] tiles,
                                                  int width, int height) throws BadSaveException {
        Scenario s = new Scenario(name, width, height, 0);
        Tile[] map = Arrays.stream(tiles).map(Tile::new).toArray(Tile[]::new);
        try {
            s.setMapGrid(map);
        } catch (CoordinateOutOfBoundsException error) {
            fail("Failed to update a scenario map for test: " + name + "\n "
                + error.getMessage());
        }
        ScenarioManager.getInstance().addScenario(s);
        try {
            ScenarioManager.getInstance().setScenario(name);
        } catch (BadSaveException error) {
            fail("Failed to update a scenario map for test: " + name + "\n "
                + error.getMessage());
        }
        return s;
    }
}