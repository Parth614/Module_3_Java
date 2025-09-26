class Printer {
    private boolean oddTurn = true; // odd thread starts

    public synchronized void printOdd(int n) {
        try {
            while (!oddTurn) {
                wait();
            }
            System.out.println(n);
            oddTurn = false;
            notify();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void printEven(int n) {
        try {
            while (oddTurn) {
                wait();
            }
            System.out.println(n);
            oddTurn = true;
            notify();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class OddThread extends Thread {
    Printer p;

    OddThread(Printer p) {
        this.p = p;
    }

    public void run() {
        for (int i = 1; i <= 20; i += 2) {
            p.printOdd(i);
        }
    }
}

class EvenThread extends Thread {
    Printer p;

    EvenThread(Printer p) {
        this.p = p;
    }

    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            p.printEven(i);
        }
    }
}

public class Code10b {
    public static void main(String[] args) {
        Printer p = new Printer();
        OddThread odd = new OddThread(p);
        EvenThread even = new EvenThread(p);

        odd.start();
        even.start();
    }
}
