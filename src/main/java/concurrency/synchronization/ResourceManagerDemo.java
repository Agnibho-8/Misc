package concurrency.synchronization;

public class ResourceManagerDemo {

    public static void main(String[] args) {
        ResourceManager resourceManager = new ResourceManager();

        // Thread 1: Reserve resource
        Thread thread1 = new Thread(() -> {
            System.out.println("Thread 1: Attempting to reserve resource...");
            try {
                resourceManager.reserve("key", "resource");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 1: Resource reserved.");
        });

        // Thread 2: Release resource
        Thread thread2 = new Thread(() -> {
            System.out.println("Thread 2: Attempting to release resource...");
            try {
                resourceManager.release("key");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 2: Resource released.");
        });

        // Start both threads
        thread1.start();
        // Introduce a delay to ensure Thread 1 acquires the lock first
        try {
            Thread.sleep(1000); // 1 second delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        thread2.start();
    }
}
