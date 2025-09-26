class Chopstick {}

class Philosopher extends Thread {
    private Chopstick left;
    private Chopstick right;
    private String name;

    Philosopher(String name, Chopstick left, Chopstick right) {
        this.name = name;
        this.left = left;
        this.right = right;
    }

    public void run() {
        try {
            System.out.println(name + " is thinking...");
            Thread.sleep(500);

            synchronized (left) {
                System.out.println(name + " picked up left chopstick");

                Thread.sleep(500);

                synchronized (right) {
                    System.out.println(name + " picked up right chopstick");
                    System.out.println(name + " is eating...");
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Code9 {
    public static void main(String[] args) {
        Chopstick c1 = new Chopstick();
        Chopstick c2 = new Chopstick();

        Philosopher p1 = new Philosopher("Philosopher 1", c1, c2);
        Philosopher p2 = new Philosopher("Philosopher 2", c2, c1);

        p1.start();
        p2.start();
    }
}
