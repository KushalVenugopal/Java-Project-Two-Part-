package researchsim.entities;

import researchsim.logging.CollectEvent;
import researchsim.logging.Logger;
import researchsim.map.Coordinate;
import researchsim.map.Tile;
import researchsim.scenario.Scenario;
import researchsim.scenario.ScenarioManager;
import researchsim.util.Collectable;


/**
 * Flora is all the plant life present in a particular region or time, generally the naturally
 * occurring (indigenous) native plants.
 * Flora can be collected by the {@link User}.
 * <p>
 * NOTE: Some methods in this class require interaction with the {@link ScenarioManager}. Only
 * interact with it when you need it.
 *
 */
public class Flora extends Entity implements Collectable {
    /**
     * Creates a flora (plant) with a given size and coordinate.
     *
     * @param size       size associated with the plant
     * @param coordinate coordinate associated with the plant
     */
    public Flora(Size size, Coordinate coordinate) {
        super(size, coordinate);
    }

    /**
     * Returns the human-readable name of this plant.
     * The name is determined by the following table.
     * <table border="1">
     *     <tr>
     *          <td colspan=2>Human-readable names</td>
     *     </tr>
     *     <tr>
     *         <td>SMALL</td>
     *         <td>Flower</td>
     *     </tr>
     *     <tr>
     *         <td>MEDIUM</td>
     *         <td>Shrub</td>
     *     </tr>
     *     <tr>
     *         <td>LARGE</td>
     *         <td>Sapling</td>
     *     </tr>
     *     <tr>
     *         <td>GIANT</td>
     *         <td>Tree</td>
     *     </tr>
     * </table>
     *
     * @return human-readable name
     */
    @Override
    public String getName() {
        String name;
        switch (getSize()) {
            case SMALL:
                name = "Flower";
                break;
            case MEDIUM:
                name = "Shrub";
                break;
            case LARGE:
                name = "Sapling";
                break;
            case GIANT:
            default:
                name = "Tree";
        }
        return name;
    }

    /**
     * A User interacts and collects this plant. Upon collection the following should occur:
     * A CollectEvent should be created with the plant and coordinate.
     * The Tile that the plant was occupying should now be unoccupied (empty).
     * The user will gain a number of points for collecting this plant determined on its size.
     * @param user - the user that collects the entity.
     * @return points earned
     */
    public int collect(User user) {
        CollectEvent collectEvent = new CollectEvent(user, this);
        int wasHere = this.getCoordinate().getIndex();

        Scenario currentScenario = ScenarioManager.getInstance().getScenario();
        Tile[] mapGrid = currentScenario.getMapGrid();

        mapGrid[wasHere].setContents(null);

        Logger log = currentScenario.getLog();
        log.add(collectEvent);

        return this.getSize().points;
    }
}
