/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 12/1/2026
 */
package week14.exceptions;

import java.util.Scanner;

public class SkippingErrors {
    static void main() {
        int sum = 0;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a series of whole numbers" +
                "separated by a comma.");
        String input = scan.nextLine();
        String[] tokens = input.split(",");
        for(int i = 0; i < tokens.length; i++){
            try {
                sum += Integer.parseInt(tokens[i]);
            } catch (NumberFormatException e){
                System.out.println("Error parsing token "+tokens[i]);
            }
        }
        System.out.println(sum);
    }
}
