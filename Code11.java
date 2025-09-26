class DownloadThread extends Thread {
    private boolean running = true;

    public void run() {
        int chunk = 1;
        while (running) {
            System.out.println("Downloading chunk " + chunk);
            chunk++;
            try {
                Thread.sleep(1000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Download stopped.");
    }

    public void stopDownload() {
        running = false;
    }
}

public class Code11 {
    public static void main(String[] args) {
        DownloadThread download = new DownloadThread();
        download.start();

        try {
            Thread.sleep(5000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Requesting to stop download...");
        download.stopDownload();
    }
}
