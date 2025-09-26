class Stock {
    private int qty = 10; // total stock

    public void buy(String customer, int count) {
        synchronized (this) {
            if (count <= qty) {
                System.out.println(customer + " bought " + count + " item(s).");
                qty -= count;
                System.out.println("Stock left: " + qty);
            } else {
                System.out.println("Sorry " + customer + ", not enough stock.");
            }
        }
    }
}

class Customer extends Thread {
    private Stock stock;
    private String name;
    private int count;

    Customer(Stock stock, String name, int count) {
        this.stock = stock;
        this.name = name;
        this.count = count;
    }

    public void run() {
        stock.buy(name, count);
    }
}

public class Code8 {
    public static void main(String[] args) {
        Stock stock = new Stock();

        Customer c1 = new Customer(stock, "Priya", 4);
        Customer c2 = new Customer(stock, "Rajesh", 5);
        Customer c3 = new Customer(stock, "Akash", 3);

        c1.start();
        c2.start();
        c3.start();
    }
}
