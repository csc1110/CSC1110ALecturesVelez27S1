/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/23/2026
 */
package week13.slides;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentDriver {

    private static Student makeStudent(String input) throws IllegalArgumentException {
        String[] tokens = input.split("\\s+");
        int id = Integer.parseInt(tokens[1]);
        if(id < 0){
            throw new IllegalArgumentException("ID must be non-negative");
        }
        return new Student(tokens[0], id);
    }
    private static Student makeStudent(String input, Scanner scan) throws IllegalArgumentException {
        Student ret = null;
        do {
            System.out.println("Enter name and id on one line");
            input = scan.nextLine();
            try {
                String[] tokens = input.split("\\s+");
                int id = Integer.parseInt(tokens[1]);
                if (id < 0) {
                    throw new IllegalArgumentException("ID must be non-negative");
                }
                ret = new Student(tokens[0], id);
            } catch (IllegalArgumentException e) {
                System.out.println("Index must be positive");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Index is out of bounds");
            }

        } while (ret != null);
        return ret;
    }

    static void main() {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the name and id of a Student of one line (e.g., Leah 2");
        String input = scanner.next();
        students.add(makeStudent(input));
    }
}
