import java.io.FileReader;
import java.io.IOException;

public class Code16 {
    public static void main(String[] args) {
        FileReader fr = null;

        try {
           
            fr = new FileReader("sample.txt");

            int c;
            while ((c = fr.read()) != -1) {
                System.out.print((char) c);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } finally {
            try {
                if (fr != null)
                    fr.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
