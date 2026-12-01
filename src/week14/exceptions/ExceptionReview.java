/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/30/2026
 */
package week14.exceptions;

import java.util.Arrays;
import java.util.Scanner;

public class ExceptionReview {
    static void main() {
        String[] guesses = new String[3];
        guesses[0] = "foo";
        guesses[1] = "1234";
        String pass = "1234";

        System.out.println(Arrays.toString(guesses));
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the index of the guess you want to check. Index can't be 0.");
        String indexS = scan.next();
        try {
            int index = Integer.parseInt(indexS);
            if(index == 0){
                throw new IllegalArgumentException("Don't enter 0!!!");
            }
            String choice = guesses[index];
            if(choice.equalsIgnoreCase(pass)){
                System.out.println("Correct!!!");
            } else {
                System.out.println("Incorrect");
            }
        } catch (NumberFormatException e){
            System.out.println("Error parsing input to an int");
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e){
            System.out.println("Bad input");
            System.out.println(e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Entered index is out of bounds");
            System.out.println(e.getMessage());
        } catch (NullPointerException e){
            System.out.println("Element compared is null");
            System.out.println(e.getMessage());
        }
    }
}
