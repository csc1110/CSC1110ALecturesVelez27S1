/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/30/2026
 */
package week14.exceptions;

public class InvalidIDException extends RuntimeException {
    public InvalidIDException(String msg){
        super("Invalid id: " + msg);
    }
}
