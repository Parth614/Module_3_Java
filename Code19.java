import java.io.File;
import java.io.IOException;

public class Code19 {
    public static void main(String[] args) {
        File file = new File("checkfile.txt");

        if (file.exists()) {
            System.out.println("File already exists.");
        } else {
            try {
                if (file.createNewFile()) {
                    System.out.println("File created successfully.");
                } else {
                    System.out.println("Failed to create file.");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
