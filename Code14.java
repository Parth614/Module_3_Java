import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class Code14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name to read (e.g. sample.txt): ");
        String fileName = sc.nextLine();
        sc.close();

        FileInputStream fis = null;

        try {
            fis = new FileInputStream(fileName); // open file
            int data;

            System.out.println("\n--- File Content ---");
            while ((data = fis.read()) != -1) { // read until end
                System.out.print((char) data);
            }
            System.out.println("\n--- End of File ---");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (fis != null) fis.close(); // close stream
            } catch (IOException e) {
                System.out.println("Error closing file.");
            }
        }
    }
}
