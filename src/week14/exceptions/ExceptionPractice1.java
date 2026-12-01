/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/30/2026
 */
package week14.exceptions;

import java.util.Scanner;

public class ExceptionPractice1 {
    static void main() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the date in the form of 'mm/dd/yyyy'");
        String input = scan.nextLine();
        try {
            String yearS = input.substring(6, 10);
            int year = Integer.parseInt(yearS);
            if (year < 2000) {
                System.out.println("Before Y2K");
            } else {
                System.out.println("On or after Y2K");
            }
        } catch (IndexOutOfBoundsException e){
            System.out.println("Error with substring indices");
            System.out.println(e.getMessage());
        } catch (NumberFormatException e){
            System.out.println("Year entered can't be parsed into an int.");
        }
    }
}
