package concurrency.completablefuture;

import java.util.concurrent.CompletableFuture;

public class LetsAsync {

    private static boolean task() throws InterruptedException {
        for (int i = 0; i < 2; i++) {
            System.out.println("task ..... .");
            Thread.sleep(1000);
        }
        return true;
    }

    private static void task2() {
        System.out.println("TASK2");
    }

    private static int task3() {
        System.out.println("TASK3");
        return 0;
    }

    public static void main(String[] args) throws InterruptedException {
        CompletableFuture.supplyAsync(() -> {
                    try {
                        return task();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                })
                .thenAccept(result -> {
                    if (result) task2();
                    else CompletableFuture.supplyAsync(() -> task3());
                });


        Thread.sleep(4000);
    }
}
