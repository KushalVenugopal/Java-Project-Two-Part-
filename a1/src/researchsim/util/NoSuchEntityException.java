package researchsim.util;

/**
 * Exception thrown when attempting to get the entity at an empty tile.
 */
public class NoSuchEntityException extends Exception {

    /**
     * Constructs a NoSuchEntityException with no detail message.
     */
    public NoSuchEntityException() {
    }

    /**
     * Constructs a NoSuchEntityException that contains a helpful detail message 
     * explaining why the exception occurred.
     * @param message detail message
     */
    public NoSuchEntityException(String message) {
        super(message);
    }

}
