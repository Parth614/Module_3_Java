import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Code21 {
    public static void main(String[] args) {
        FileInputStream fis = null;
        FileOutputStream fos = null;

        try {
            fis = new FileInputStream("source.txt");  // source file
            fos = new FileOutputStream("destination.txt"); // target file

            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }

            System.out.println("File copied successfully.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (fis != null)
                    fis.close();
                if (fos != null)
                    fos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
