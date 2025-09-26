import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;

class Task implements Runnable {
    private ReentrantLock lock1;
    private ReentrantLock lock2;
    private String name;

    Task(ReentrantLock l1, ReentrantLock l2, String n) {
        lock1 = l1;
        lock2 = l2;
        name = n;
    }

    public void run() {
        try {
            if (lock1.tryLock(1, TimeUnit.SECONDS)) {
                System.out.println(name + " got lock1");
                Thread.sleep(500);
                if (lock2.tryLock(1, TimeUnit.SECONDS)) {
                    System.out.println(name + " got lock2");
                } else {
                    System.out.println(name + " couldn't get lock2, releasing lock1");
                    lock1.unlock();
                }
            } else {
                System.out.println(name + " couldn't get lock1");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Code13 {
    public static void main(String[] args) {
        ReentrantLock lock1 = new ReentrantLock();
        ReentrantLock lock2 = new ReentrantLock();

        Thread t1 = new Thread(new Task(lock1, lock2, "Thread 1"));
        Thread t2 = new Thread(new Task(lock2, lock1, "Thread 2"));

        t1.start();
        t2.start();
    }
}
