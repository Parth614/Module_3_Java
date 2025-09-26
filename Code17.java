import java.io.FileWriter;
import java.io.IOException;

public class Code17 {
    public static void main(String[] args) {
        String data = "Writing to a file using FileWriter";

        FileWriter fw = null;
        try {
            fw = new FileWriter("example.txt");

            fw.write(data);

            System.out.println("Data written to example.txt successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        } finally {
            try {
                if (fw != null)
                    fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
