class AutoSave extends Thread {
    public void run() {
        try {
            while (true) {
                System.out.println("Auto-Save in progress...");
                Thread.sleep(3000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public class Code6 {
    public static void main(String[] args) {
        AutoSave t = new AutoSave();
        t.setDaemon(true);
        t.start();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Processing step " + i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {}
        }

        System.out.println("Main done");
    }
}
