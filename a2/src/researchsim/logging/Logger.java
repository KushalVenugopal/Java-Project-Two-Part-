package researchsim.logging;

import java.util.ArrayList;
import java.util.List;

/**
 * A detailed log that contains a record of {@link Event}s and contains some event statistics.
 *
 */
public class Logger {

    /**
     * Number of entities collected
     */
    private int numberOfEntities = 0;

    /**
     * Number of tiles traversed
     */
    private int numberOfTiles = 0;

    /**
     * Number of points earned
     */
    private int numberOfPoints = 0;

    /**
     * List of all events logged
     */
    private final List<Event> allEvents = new ArrayList<>();

    /**
     * Creates a new logger to maintain a list of events that occur in a scenario.
     * A logger keeps track of the following statistics (starting at 0):
     *
     * The number of entities that have been collected
     * The number of tiles that have been travelled
     * The number of points that have been earned
     */
    public Logger() {
        
    }

    /**
     * Returns how many tiles have been traversed by entities.
     * @return tiles traversed
     */
    public int getTilesTraversed() {
        return this.numberOfTiles;
    }

    /**
     * Returns how many entities have been collected by a user.
     * @return entities collected
     */
    public int getEntitiesCollected() {
        return this.numberOfEntities;
    }

    /**
     * Returns the number of points earned in a scenario.
     * @return points earned
     */
    public int getPointsEarned() {
        return this.numberOfPoints;
    }

    /**
     * Returns all the events that have been logged.
     * Adding or removing elements from the returned list should not affect the original list.
     * @return all events that have been logged
     */
    public List<Event> getEvents() {
        return this.allEvents;
    }

    /**
     * Adds an event to the log.
     * If an event is a CollectEvent then the number of entities collected should be incremented.
     * Additionally, the number of points for collecting that entity should be recorded.
     *
     * If an event is a MoveEvent then the number of tiles traversed should be incremented 
     * by the distance travelled in this event.
     * @param event - the new event
     */
    public void add(Event event) {
        this.allEvents.add(event);
        
        if (event instanceof CollectEvent) {
            this.numberOfEntities++;
            int points = ((CollectEvent) event).getTarget().getSize().points;
            this.numberOfPoints += points;
        } else if (event instanceof MoveEvent) {
            int distance = event.getEntity().getSize().moveDistance;
            this.numberOfTiles += distance;
        }
    }

    /**
     * Returns the string representation of the event log. The format of the string 
     * to return is:
     *  logEntry
     *  logEntry
     *  ...
     * Where:
     * logEntry is the Event.toString() of an event in the log
     * IMPORTANT: The log entries should appear in the order in which they were added. 
     * Additionally, each entry should be separated by a system-dependent line separator.
     * For example:
     *
     *  Dave [User] at (13,13)
     *  MOVED TO (12,12)
     *  -----
     *  Dave [User] at (12,12)
     *  COLLECTED
     *  Dog [Fauna] at (11,12) [LAND]
     *  -----
     *
     * Note that there is no trailing newline.
     * @return human-readable string representation of log
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        String separator = "";
        for (Event event : allEvents) {
            result.append(separator);
            result.append(event);
            separator = System.lineSeparator();
        }
        
        return result.toString();
    }
    

}
