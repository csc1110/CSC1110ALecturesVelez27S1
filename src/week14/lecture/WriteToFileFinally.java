/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 12/1/2026
 */
package week14.lecture;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;

public class WriteToFileFinally {
    static void main(){
        String[] words = {"hello", "world", "how", "are"};
        //String filename = "output1.txt";
        //String filename = "C:\\Users\\velez\\OneDrive - Milwaukee School " +
        //"of Engineering\\IntelliJ\\AY2027\\CSC1110A\\" +
        //"CSC1110ALecturesVelez27S1\\output2.txt";
        String filename = "data/output3.txt";
        try {
            writeFile(words, filename);
        } catch (IOException e){
            System.out.println("Error opening or writing to file.");
            System.out.println(e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Error with the index");
        }
    }
    private static void writeFile(String[] words, String filename)
            throws IOException {
        Path p = Path.of(filename);
        OutputStream out = Files.newOutputStream(p);
        PrintWriter printWriter = new PrintWriter(out);
        try {
            for (int i = 0; i < words.length + 1; i++) {
                printWriter.println(words[i]);
            }
        }  finally {
            printWriter.close();
        }
    }
}
