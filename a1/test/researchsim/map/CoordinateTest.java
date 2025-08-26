package researchsim.map;

import researchsim.map.Coordinate;
import researchsim.map.TileType;

import org.junit.*;
import researchsim.scenario.Scenario;
import researchsim.scenario.ScenarioManager;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CoordinateTest {

    private Coordinate emptyCoordinate, axesCoordinate, indexCoordinate;
    private int width, height;
    @Before
    public void setup() {
        this.emptyCoordinate = new Coordinate();
        this.axesCoordinate = new Coordinate(1, 2);
        this.indexCoordinate = new Coordinate(5);

        ScenarioManager currentManager = ScenarioManager.getInstance();
        Scenario currentScenario = new Scenario("Test Scenario", 10, 12);
        currentManager.addScenario(currentScenario);
    }

    @Test
    public void CoordinateTest() {
        int emptyX = this.emptyCoordinate.getX();
        int emptyY = this.emptyCoordinate.getY();
        int emptyIndex = this.emptyCoordinate.getIndex();

        int axesX = this.axesCoordinate.getX();
        int axesY = this.axesCoordinate.getY();
        
        int index = this.indexCoordinate.getIndex();
        
        assertEquals("Incorrect x initiated", 0, emptyX);
        assertEquals("Incorrect y initiated", 0, emptyY);
        assertEquals("Incorrect z initiated", 0, emptyIndex);
        
        assertEquals("Incorrect x initiated", 1, axesX);
        assertEquals("Incorrect y initiated", 2, axesY);
        
        assertEquals("Incorrect index initiated", 5, index);
    }

    @Test
    public void getXTest() {
        assertEquals("Incorrect x", 1, this.axesCoordinate.getX());
    }

    @Test
    public void getYTest() {
        assertEquals("Incorrect y", 2, this.axesCoordinate.getY());
    }

    @Test
    public void getIndexTest() {
        assertEquals("Incorrect index", 5, this.indexCoordinate.getIndex());
    }
    
    @Test
    public void isInBoundsTest() {
        try{
            assertTrue("At least one of the axes are out of bounds", axesCoordinate.isInBounds());
        } catch(NullPointerException e) {
            
        }
        
    }
    
    @Test
    public void convertTest() {
        try {
            assertEquals("Wrong conversion from axes to index",
                    21, Coordinate.convert(1, 2));
        } catch(NullPointerException e) {
            
        }
        
    }
    
    @Test
    public void toStringTest() {
        assertEquals("The Strings don't match", "(1,2)", this.axesCoordinate.toString());
    }

}