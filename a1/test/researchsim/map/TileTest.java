package researchsim.map;

import org.junit.rules.ExpectedException;
import researchsim.entities.Entity;
import researchsim.entities.Fauna;
import researchsim.entities.Flora;
import researchsim.entities.Size;
import researchsim.map.Coordinate;
import researchsim.map.TileType;

import org.junit.*;
import researchsim.scenario.Scenario;
import researchsim.scenario.ScenarioManager;
import researchsim.util.NoSuchEntityException;

import static org.junit.Assert.*;

public class TileTest {

    private Tile tile;
    private Entity entity;
    private Coordinate coordinate;
    private Tile nullTile;
    @Before
    public void setup() {
        this.coordinate = new Coordinate(1, 2);
        this.entity = new Fauna(Size.SMALL, this.coordinate, TileType.LAND);
        this.tile = new Tile(TileType.LAND);
        this.tile.setContents(this.entity);

        this.nullTile = new Tile(TileType.LAND);
        this.nullTile.setContents(null);
        
    }

    @Test
    public void TileTest() {
        assertEquals("Incorrect tile type initiated", TileType.LAND, this.tile.getType());
    }

    @Test
    public void getTypeTest() {
        assertEquals("Incorrect tile type initiated", TileType.LAND, this.tile.getType());
    }

    @Test(expected=NoSuchEntityException.class)
    public void getContentsTest() throws NoSuchEntityException {
        assertEquals("Incorrect contents", this.entity, this.tile.getContents());
        
        try {
            Entity nullEntity = this.nullTile.getContents();
        } catch (NoSuchEntityException e) {
            assertNull("This tile is empty", this.nullTile.getContents());
        }

    }

    @Test
    public void setContentsTest() throws NoSuchEntityException {
        Entity newEntity = new Flora(Size.LARGE, this.coordinate);
        this.tile.setContents(newEntity);
        
        assertEquals("Entity not set properly", newEntity, this.tile.getContents());
    }

    @Test
    public void hasContentsTest() {
        assertTrue("The tile doesn't contain contents", this.tile.hasContents());
        assertFalse("The tile contains contents", this.nullTile.hasContents());
    }
}