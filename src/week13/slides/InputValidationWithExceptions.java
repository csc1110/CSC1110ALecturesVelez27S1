/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/23/2026
 */
package week13.slides;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InputValidationWithExceptions {
    static void main() {
        String[] guesses = new String[3];
        guesses[0] = "foobar";
        guesses[1] = "1234";
        int pass = 1234;
        System.out.println("Guesses "+ Arrays.asList(guesses));

        Scanner scan = new Scanner(System.in);
        int index = 0;
        boolean done = false;
        do {
            try {
                System.out.println("\nEnter a non-negative whole number for the index.");
                index = scan.nextInt();
                if (index < 0) {
                    throw new IllegalArgumentException("Input must be non-negative");
                }
                System.out.println("Index is " + index);
                System.out.println("Element at index " + guesses[index]);
                System.out.println("Guess equals pass: " +
                        (Integer.parseInt(guesses[index]) == pass));
                done = true;
            } catch (InputMismatchException e) {
                System.out.println("Error entering a whole number.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Provide index is in valid " + index);
            } catch (NullPointerException e) {
                System.out.println("Reference object set to null at index " + index);
                System.out.println(e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("String must be an int");
            } catch (IllegalArgumentException e) {
                System.out.println("Index must be positive ");
                System.out.println(e.getMessage());
            }
            if(scan.hasNextLine()){
                scan.nextLine();
            }
        } while (!done);
    }
}
