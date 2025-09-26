import java.io.FileOutputStream;
import java.io.IOException;

public class Code15 {
    public static void main(String[] args) {
        String data = "Java I/O Streams Example";
        FileOutputStream fos = null;

        try {
            
            fos = new FileOutputStream("output.txt");

            byte[] bytes = data.getBytes();

            // Write bytes to file
            fos.write(bytes);

            System.out.println("Data written to output.txt successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        } finally {
            try {
                if (fos != null)
                    fos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
