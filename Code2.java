
class ReverseRunnable implements Runnable {
    private String word;

    ReverseRunnable(String word) {
        this.word = word;
    }

    @Override
    public void run() {
        for (int i = word.length() - 1; i >= 0; i--) {
            System.out.print(word.charAt(i) + " ");
            try {
                Thread.sleep(500); // half second pause
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Code2 {
    public static void main(String[] args) {
        ReverseRunnable r = new ReverseRunnable("MULTITHREADING");
        Thread t = new Thread(r);
        t.start();
    }
}

