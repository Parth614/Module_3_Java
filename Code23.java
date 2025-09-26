import java.io.RandomAccessFile;
import java.io.IOException;

public class Code23 {
    public static void main(String[] args) {
        try {
            RandomAccessFile raf = new RandomAccessFile("randomfile.txt", "rw");

            raf.writeUTF("Hello Java RandomAccessFile");

            System.out.println("Initial file content:");
            raf.seek(0); 
            System.out.println(raf.readUTF());

            raf.seek(6); 
            raf.writeUTF("World!");

            System.out.println("File content after overwrite:");
            raf.seek(0);
            System.out.println(raf.readUTF());

            raf.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
