/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/23/2026
 */
package week13.lecture;

import java.util.Scanner;

public class Practice {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the date in the form mm/dd/yyyy");
        String input = scanner.nextLine();
        try {
            String yearS = input.substring(6, 10);
            int year = Integer.parseInt(yearS);
            if (year < 0) {
                throw new IllegalArgumentException("Invalid year " + year);
            }
            if(year < 2000){
                System.out.println("Before y2k");
            } else {
                System.out.println("After");
            }
        } catch (NumberFormatException e){

        } catch (IllegalArgumentException e){

        } catch (IndexOutOfBoundsException e){

        }





    }
}
