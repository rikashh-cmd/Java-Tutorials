import java.io.*;

public class CopyFile {
    public static void main(String[] args) {
        try (
            BufferedReader reader = new BufferedReader(new FileReader("input.txt"));
            PrintWriter writer = new PrintWriter(new FileWriter("output.txt"))
        ) {
            String line;

            while ((line = reader.readLine()) != null) {
                writer.println(line.toUpperCase());
            }

            System.out.println("Copied text to output.txt");
        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        }
    }
}