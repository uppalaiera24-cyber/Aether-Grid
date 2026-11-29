
package exceptions;

public class WorkloadException extends Exception {

    // Constructor with error message
    public WorkloadException(String message) {
        super(message);
    }

    // Constructor with error message and cause
    public WorkloadException(String message, Throwable cause) {
        super(message, cause);
    }
}
