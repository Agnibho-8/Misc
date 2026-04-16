package concurrency.future;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class WaitAsync {
    static  ExecutorService executorService = Executors.newFixedThreadPool(2);
    public static void main(String[] args) throws InterruptedException {

        System.out.println("Before: " + Thread.currentThread());

        executorService.submit(() -> {
            try {
                myAsyncTask();
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        System.out.println("After: " + Thread.currentThread());

        Thread.sleep(15000);
        executorService.shutdown();
    }

    private static void myAsyncTask() throws ExecutionException, InterruptedException{
        System.out.println("Inside Async task, before: " + Thread.currentThread());
        Future future = executorService.submit(() -> {
            try {
                longRunningTask();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        System.out.println("Inside Async task, after: " + Thread.currentThread());
        try {
            future.get(3, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            System.out.println("timed out");
            future.cancel(true);
        }
        System.out.println("Async task done! "  + Thread.currentThread());
    }

    private static void longRunningTask() throws InterruptedException {
        System.out.println("Inside long running task: " + Thread.currentThread());
        for (int i = 0; i < 5; i++) {
            System.out.println("sleeping: " + i);
            Thread.sleep(1000);
        }
        System.out.println("long running task done! " + Thread.currentThread());
    }
}
