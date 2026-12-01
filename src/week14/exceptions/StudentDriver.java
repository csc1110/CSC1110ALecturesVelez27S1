/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/30/2026
 */
package week14.exceptions;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentDriver {
    //Example of when not to catch an exception.
    //1. Method returns an object
    //2. Method does not have ability to communicate with user
    private static Student makeStudent(String input) {
        String[] tokens = input.split("\\s+");
        int id = Integer.parseInt(tokens[1]);
        if(id < 0){
            throw new InvalidIDException(String.valueOf(id));
        }
        return new Student(tokens[0], id);
    }
    static void main() {
        Scanner scan = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        do {
            System.out.println("Enter name and id on a single line, separated by space. ");
            String input = scan.nextLine();
            try {
                students.add(makeStudent(input));
            } catch (NumberFormatException e) {
                System.out.println("Error, id needs to be an int");
            }
        } while (students.size() < 10);
    }
}
