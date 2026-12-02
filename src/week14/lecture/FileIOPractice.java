/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 12/2/2026
 */
package week14.lecture;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class FileIOPractice {
    static void main() {
        String msg = "Hello world!";
        String filename = "data/output5.txt";

        Path p = Path.of(filename);
        try(OutputStream out = Files.newOutputStream(p);
            PrintWriter printWriter = new PrintWriter(out)) {
            for(int i = 0; i < msg.length(); i++){
                printWriter.println(msg.charAt(i));
            }
            //printWriter.close();
        } catch (IOException e){
            System.out.println("Error opening and writing to file.");
        }
        try(InputStream in = Files.newInputStream(Path.of(filename));
            Scanner fileIn = new Scanner(in);) {

            while(fileIn.hasNext()) {
                System.out.println(fileIn.next());
            }
            //fileIn.close();
        } catch (IOException e){
            System.out.println("Error opening or reading from file");
            System.out.println(e.getMessage());
        }


    }
}
