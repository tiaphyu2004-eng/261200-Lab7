//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/**
 * Custom unchecked exception to represent a significant grade failure
 * (average score below 40).
 */
public class FailedSignificantlyException extends RuntimeException {

    /**
     * Constructs a new FailedSignificantlyException with the specified detail message.
     *
     * @param message the detail message describing the failure scenario
     */
    public FailedSignificantlyException(String message) {
        super(message);
    }
}

