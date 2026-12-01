/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 12/1/2026
 */
package week14.practice;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;

public class WriteToFileFinally {
    static void main() {
        String[] words = {"foo", "bar", "taco", "cat"};
        String filename = "data/output2.txt";
        try{
            writeArray(words, filename);
        } catch (IOException e){
            System.out.println("Error opening or writing to file: "+filename);
        } catch (IndexOutOfBoundsException e){
            System.out.println("Invalid index");
            System.out.println(e.getMessage());
        }
    }
    private static void writeArray(String[] values, String filename)
            throws IOException {
        OutputStream out = Files.newOutputStream(Path.of(filename));
        PrintWriter printWriter = new PrintWriter(out);
        try {
            for (int i = 0; i < values.length + 1; i++) {
                printWriter.println(values[i]);
            }
        } finally {
            printWriter.close();
        }

    }
}
