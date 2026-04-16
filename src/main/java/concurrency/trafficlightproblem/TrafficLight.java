package concurrency.trafficlightproblem;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class TrafficLight {
    private Semaphore red = new Semaphore(1);
    private Semaphore green = new Semaphore(0);
    private Semaphore yellow = new Semaphore(0);
    private final int MAX_RUN;

    public TrafficLight(int num) {
        MAX_RUN = num;
    }

    private void red() {
        for (int i = 0; i < MAX_RUN; i++) {
            try {
                red.acquire();
                System.out.println("RED");
                green.release();
            } catch (InterruptedException e) {
            }
        }
    }

    private void green() {
        for (int i = 0; i < MAX_RUN; i++) {
            try {
                green.acquire();
                System.out.println("GREEN");
                yellow.release();
            } catch (InterruptedException e) {
            }
        }
    }

    private void yellow() {
        for (int i = 0; i < MAX_RUN; i++) {
            try {
                yellow.acquire();
                System.out.println("YELLOW");
                red.release();
            } catch (InterruptedException e) {
            }
        }
    }

    public static void main(String[] args) {
        TrafficLight trafficLight = new TrafficLight(10);
        ExecutorService executorService = Executors.newCachedThreadPool();

        executorService.execute(trafficLight::red);
        executorService.execute(trafficLight::green);
        executorService.execute(trafficLight::yellow);
    }
}
