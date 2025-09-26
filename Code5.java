class Worker extends Thread {
    Worker(String name) {
        super(name); 
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " running, step " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(getName() + " finished");
    }
}

public class Code5 {
    public static void main(String[] args) {
        Worker w1 = new Worker("Worker-1");
        Worker w2 = new Worker("Worker-2");
        Worker w3 = new Worker("Worker-3");

        
        w1.setPriority(Thread.MIN_PRIORITY);   
        w2.setPriority(Thread.NORM_PRIORITY);  
        w3.setPriority(Thread.MAX_PRIORITY);   

        w1.start();
        w2.start();
        w3.start();
    }
}
