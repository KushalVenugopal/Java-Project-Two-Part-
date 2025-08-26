package researchsim.logging;

import researchsim.entities.Entity;
import researchsim.entities.User;

import java.util.StringJoiner;

/**
 * The collection of an entity that implemented {@link researchsim.util.Collectable} by a
 * {@link User}.
 *
 */
public class CollectEvent extends Event {

    /**
     * The target for the user to collect
     */
    private final Entity target;

    /**
     * Creates a new collect event, this is an event where a user collects research on an entity.
     * @param user - the user collecting a target
     * @param target - the target entity that is being collected
     */
    public CollectEvent(User user, Entity target) {
        super(user, target.getCoordinate());
        this.target = target;
    }

    /**
     * Returns the target that was collected.
     * @return event target
     */
    public Entity getTarget() {
        return this.target;
    }

    /**
     * Returns the string representation of the collect event.
     * The format of the string to return is:
     *
     *  user
     *  COLLECTED
     *  entity
     *  -----
     * Where:
     * user is the toString() of the user that collected the entity
     * entity is the toString() of the collected entity
     * IMPORTANT: The coordinate in the user string should be the coordinate 
     * that the user was in when the event occurred and NOT its current coordinate
     * ADDITIONALLY: The coordinate in the entity string should be the coordinate 
     * that the entity was in when the event occurred and NOT its current coordinate
     *
     * Each entry should be separated by a system-dependent line separator.
     *
     * For example:
     *
     *  Dave [User] at (12,12)
     *  COLLECTED
     *  Dog [Fauna] at (11,12) [LAND]
     *  -----
     *
     * Note that there is no trailing newline.
     * @return human-readable string representation of this collect event
     */
    @Override
    public String toString() {
        String user = getEntity().toString();
        String target = getTarget().toString();
        StringJoiner result = new StringJoiner(System.lineSeparator());
        result.add(
                user.replace(getEntity().getCoordinate().toString(),
                        this.getInitialCoordinate().toString()));
        result.add("COLLECTED");
        result.add(
                target.replace(getTarget().getCoordinate().toString(),
                        this.getCoordinate().toString()));
        result.add("-".repeat(5));

        return result.toString();
    }
}
