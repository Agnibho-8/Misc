package concurrency.future;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureExample {
    public static void main(String[] args) {
        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> {
            // Perform some long-running computation
            return 10;
        });

        CompletableFuture<String> future2 = future1.thenApplyAsync(result -> {
            // Transform the result of future1
            return "Result is: " + result.toString();
        });

        future2.thenAcceptAsync(result -> {
            // Print the final result
            System.out.println(result);
        });

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Wait for the asynchronous computation to complete
//        future2.join();
        try {
            System.out.println(future2.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}

