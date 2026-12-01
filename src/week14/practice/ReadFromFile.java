/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 12/1/2026
 */
package week14.practice;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class ReadFromFile {
    static void main() {
        String filename = "data/output2.txt";
        try {
            readFile(filename);
        } catch (IOException e){
            System.out.println("Error opening or reading file");
            System.out.println(e.getMessage());
        }
    }
    private static void readFile(String filename)
            throws IOException {
        InputStream in = Files.newInputStream(Path.of(filename));
        Scanner fileIn = new Scanner(in);
        while(fileIn.hasNextLine()){
            System.out.println(fileIn.nextLine());
        }
        fileIn.close();
    }
}
