public class CounterThreads {

    public static void main(String[] args) {

        // Thread 1: count up from 0 to 20
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i <= 20; i++) {
                System.out.println("Count Up: " + i);
                try {
                    Thread.sleep(100); // small delay for visibility
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Start thread 1
        thread1.start();

        // Wait for thread 1 to finish
        try {
            thread1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Thread 2: count down from 20 to 0
        Thread thread2 = new Thread(() -> {
            for (int i = 20; i >= 0; i--) {
                System.out.println("Count Down: " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Start thread 2
        thread2.start();

        // Wait for thread 2 to finish
        try {
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Counting complete!");
    }
}
