package random;

public class SampleApp {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < 1000; i++) {
            System.out.println("Waiting .." + i);
            Thread.sleep(1000);
        }
    }
}
