class T1 extends Thread {
    public void run() {
        try {
            for (int i = 0; i < 5; i++) {  // prints 5 times
                System.out.println("Thread 1");
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class T2 extends Thread {
    public void run() {
        try {
            for (int i = 0; i < 5; i++) {  // prints 5 times
                System.out.println("Thread 2");
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Code3 {
    public static void main(String[] args) {
        T1 t1 = new T1();
        T2 t2 = new T2();
        t1.start();
        t2.start();
    }
}
