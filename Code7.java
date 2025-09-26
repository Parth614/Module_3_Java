class TicketCounter {
    int tickets = 5;

    public synchronized void bookTicket(String name, int num) {
        if (num <= tickets) {
            System.out.println(name + " booked " + num + " ticket(s)");
            tickets -= num;
            System.out.println("Remaining: " + tickets);
        } else {
            System.out.println("Sorry " + name + ", not enough tickets");
        }
    }
}

class User extends Thread {
    TicketCounter counter;
    String name;
    int num;

    User(TicketCounter c, String n, int t) {
        counter = c;
        name = n;
        num = t;
    }

    public void run() {
        counter.bookTicket(name, num);
    }
}

public class Code7 {
    public static void main(String[] args) {
        TicketCounter c = new TicketCounter();

        User u1 = new User(c, "Alice", 2);
        User u2 = new User(c, "Bob", 3);
        User u3 = new User(c, "Charlie", 2);

        u1.start();
        u2.start();
        u3.start();
    }
}
