package concurrency.trafficlightproblem;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TrafficLightWithLock {
    private final int MAX_RUN;
    enum Light { RED, GREEN, YELLOW }
    private final Lock lock = new ReentrantLock();
    private Light turn = Light.RED;
    private final Condition red = lock.newCondition();
    private final Condition green = lock.newCondition();
    private final Condition yellow = lock.newCondition();

    public TrafficLightWithLock(int MAX_RUN) {
        this.MAX_RUN = MAX_RUN;
    }

    private void red() {
        for (int i = 0; i < MAX_RUN; i++) {
            try {
                lock.lockInterruptibly();
                while(turn != Light.RED) {
                    System.out.println("Waiting for red");
                    red.await();
                }
                System.out.println("RED");
                turn = Light.GREEN;
                green.signal();
            }catch (InterruptedException e){
                System.out.println(e);
            }
            finally {lock.unlock();}
        }
    }

    private void green() {
        for (int i = 0; i < MAX_RUN; i++) {
            try {
                lock.lock();
                while(turn != Light.GREEN) {
                    green.await();
                }
                System.out.println("GREEN");
                turn = Light.YELLOW;
                yellow.signal();
            }catch (InterruptedException e){
                System.out.println(e);
            }
            finally {lock.unlock();}
        }
    }

    private void yellow() {
        for (int i = 0; i < MAX_RUN; i++) {
            try {
                lock.lock();
                while(turn != Light.YELLOW) {
                    yellow.await();
                }
                System.out.println("YELLOW");
                turn = Light.RED;
                red.signal();
            }catch (InterruptedException e){
                System.out.println(e);
            }
            finally {lock.unlock();}
        }
    }

    /**
     * ** java.lang.IllegalMonitorStateException **
     * Note : Exception in thread "pool-1-thread-1" Exception in thread "pool-1-thread-2" java.lang.IllegalMonitorStateException
     *
     * if condition called outside of lock (sync block)
     */


    public static void main(String[] args) {
        TrafficLightWithLock trafficLight = new TrafficLightWithLock(10);
        ExecutorService executorService = Executors.newCachedThreadPool();

        executorService.execute(trafficLight::red);
        executorService.execute(trafficLight::green);
        executorService.execute(trafficLight::yellow);

        try {
            executorService.awaitTermination(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        executorService.shutdown();
    }
}
