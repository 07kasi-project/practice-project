public class ExampleThreads {

    // Practice Task:
    //Write a thread that prints numbers 1–5 with 1s delay
    //
    //Try both: Thread and Runnable ways
    public static void main(String[] args) {
        // Using Thread
        Thread thread1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread 1: " + i);
                try {
                    Thread.sleep(10); // 10 milliseconds delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Using Runnable
        Runnable runnable = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Runnable: " + i);
                try {
                    Thread.sleep(1000); // 1 second delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        Thread thread2 = new Thread(runnable);

        // Start both threads
        thread1.start();
        thread2.start();
    }

}

