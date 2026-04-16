package concurrency.executor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TestExecutor {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        List<Future> futureList = new ArrayList<>();
        for (int l = 0; l < 2; l++) {
            int finalL = l;
            Future future = executorService.submit(
                    () -> {
                        for (int i = 0; i < 3; i++) {
                            for (int j = 0; j < 3; j++) {
                                System.out.println(finalL + "---" + i + "-" + j);
                            }
                        }
                    }
            );

            futureList.add(future);
        }

//        futureList.stream()
//                .forEach(future -> {
//                    try {
//                        future.get();
//                    } catch (InterruptedException e) {
//                        throw new RuntimeException(e);
//                    } catch (ExecutionException e) {
//                        throw new RuntimeException(e);
//                    }
//                });
        executorService.shutdown();
    }
}
