package concurrency.callable;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExample {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            // Perform some long-running computation
            return 42;
        };

        Future<Integer> future = executor.submit(task);

        // Wait for the computation to complete and get the result
        Integer result = future.get();

        System.out.println(result);

        executor.shutdown();
    }
}

