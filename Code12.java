import java.util.concurrent.locks.ReentrantLock;

class Counter {
    private int count = 0;
    private ReentrantLock lock = new ReentrantLock();

    public void incrementWithLock() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }

    public void incrementWithoutLock() {
        count++;
    }

    public int getCount() {
        return count;
    }

    public void reset() {
        count = 0;
    }
}

class Worker extends Thread {
    private Counter counter;
    private boolean useLock;

    Worker(Counter c, boolean useLock) {
        this.counter = c;
        this.useLock = useLock;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            if (useLock) {
                counter.incrementWithLock();
            } else {
                counter.incrementWithoutLock();
            }
        }
    }
}

public class Code12 {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Worker w1 = new Worker(counter, false);
        Worker w2 = new Worker(counter, false);

        w1.start();
        w2.start();

        w1.join();
        w2.join();

        System.out.println("Final count WITHOUT lock: " + counter.getCount());

       
        counter.reset();

        Worker w3 = new Worker(counter, true);
        Worker w4 = new Worker(counter, true);

        w3.start();
        w4.start();

        w3.join();
        w4.join();

        System.out.println("Final count WITH lock: " + counter.getCount());
    }
}
