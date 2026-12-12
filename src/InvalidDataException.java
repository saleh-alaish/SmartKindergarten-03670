/**
 * Thrown when wrong data is given to the system,
 * for example an empty name or a full classroom.
 *
 * @author Saleh
 * @version 2.0
 */
public class InvalidDataException extends Exception {

    /**
     * Creates the exception with a message.
     *
     * @param message the reason for the error
     */
    public InvalidDataException(String message) {
        super(message);
    }
}
