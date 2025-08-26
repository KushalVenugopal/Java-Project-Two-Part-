package researchsim.entities;

import researchsim.map.Coordinate;
import researchsim.map.TileType;

import org.junit.*;
import static org.junit.Assert.assertEquals;

public class FaunaTest {
    
    private Fauna landFauna, oceanFauna, sandFauna, mountainFauna;
    private Coordinate coordinate;
    @Before
    public void setup() {
        this.coordinate = new Coordinate(1, 2);
        this.landFauna = new Fauna(Size.SMALL, coordinate, TileType.LAND);
        this.oceanFauna = new Fauna(Size.MEDIUM, coordinate, TileType.OCEAN);
        this.sandFauna = new Fauna(Size.LARGE, coordinate, TileType.SAND);
        this.mountainFauna = new Fauna(Size.GIANT, coordinate, TileType.MOUNTAIN);
    }
    
    @Test
    public void FaunaTest() {
        TileType habitat = this.mountainFauna.getHabitat();
        Size size = this.mountainFauna.getSize();
        Coordinate coordinate = this.mountainFauna.getCoordinate();
        assertEquals("Incorrect habitat taken", TileType.MOUNTAIN, habitat);
        assertEquals("Incorrect size taken", Size.GIANT, size);
        assertEquals("Incorrect coordinate taken", this.coordinate, coordinate);
    }
    
    @Test
    public void getHabitatTest() {
        assertEquals("Incorrect tile type.", TileType.LAND, this.landFauna.getHabitat());
        assertEquals("Incorrect tile type.", TileType.OCEAN, this.oceanFauna.getHabitat());
        assertEquals("Incorrect tile type.", TileType.SAND, this.sandFauna.getHabitat());
        assertEquals("Incorrect tile type.", TileType.MOUNTAIN, this.mountainFauna.getHabitat());
    }
    
    @Test
    public void getNameTest() {
        assertEquals("Incorrect name.", "Mouse", this.landFauna.getName());
        assertEquals("Incorrect name.", "Fish", this.oceanFauna.getName());
    }
    
    @Test
    public void toStringTest() {
        String testString = "Mouse [Fauna] at (1,2) [LAND]";
        assertEquals("The strings do not match", testString, this.landFauna.toString());
    }
    
}