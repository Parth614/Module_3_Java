class Data {
    private int value;
    private boolean available = false;

    public synchronized void produce(int v) {
        try {
            while (available) {
                wait(); // wait if buffer is full
            }
            value = v;
            System.out.println("Produced: " + value);
            available = true;
            notify(); // notify consumer
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void consume() {
        try {
            while (!available) {
                wait(); // wait if buffer is empty
            }
            System.out.println("Consumed: " + value);
            available = false;
            notify(); // notify producer
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class Producer extends Thread {
    Data d;

    Producer(Data d) {
        this.d = d;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            d.produce(i);
            try { Thread.sleep(500); } catch (Exception e) {}
        }
    }
}

class Consumer extends Thread {
    Data d;

    Consumer(Data d) {
        this.d = d;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            d.consume();
            try { Thread.sleep(800); } catch (Exception e) {}
        }
    }
}

public class Code10a {
    public static void main(String[] args) {
        Data d = new Data();
        Producer p = new Producer(d);
        Consumer c = new Consumer(d);

        p.start();
        c.start();
    }
}

