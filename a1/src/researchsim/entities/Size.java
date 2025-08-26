package researchsim.entities;

/**
 * This enum governs the base attributes of each entity. 
 * An Entity will always have an associated size.
 */
public enum Size {

    /** An entity that is small in physical size.
     * Smaller than a desktop PC.
     */
    SMALL,
    /** An entity that is medium in physical size.
     * Larger than a desktop PC but smaller than a human.
     */
    MEDIUM,
    /** An entity that is large in physical size.
     * Larger than a human but smaller than a car.
     */
    LARGE,
    /** An entity that is ginormous in physical size.
     * Anything that is larger than a car.
     * Ginormous (slang: meaning extremely large or huge)
     */
    GIANT

}
