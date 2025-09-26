
class EvenThread extends Thread {
    @Override
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
            try {
                Thread.sleep(500); // 500 ms delay
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }
    }
}


public class Code1 {
    public static void main(String[] args) {
        EvenThread t1 = new EvenThread();
        t1.start(); // start the thread
    }
}
