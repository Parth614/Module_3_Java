class Countdown extends Thread {
    public void run() {
        try {
            for (int i = 10; i >= 1; i--) {
                System.out.println("Countdown: " + i);
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class Tick extends Thread {
    public void run() {
        try {
            for (int i = 0; i < 20; i++) { 
                System.out.println("Tick...");
                Thread.sleep(500); 
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Code4 {
    public static void main(String[] args) {
        Countdown c = new Countdown();
        Tick t = new Tick();

        c.start();
        t.start();
    }
}
