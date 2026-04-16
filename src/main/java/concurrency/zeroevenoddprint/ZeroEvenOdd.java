package concurrency.zeroevenoddprint;

import java.util.concurrent.Semaphore;

class ZeroEvenOdd {
    private final int n;
    private final Semaphore zero = new Semaphore(1);
    private final Semaphore even = new Semaphore(0);
    private final Semaphore odd = new Semaphore(0);

    public ZeroEvenOdd(int n) {
        this.n = n;
    }

    public void zero() throws InterruptedException {
        for (int i = 1; i <= n; i++) {
            zero.acquire();
            printNumber(0);
            if (i % 2 == 0) {
                even.release();
            } else {
                odd.release();
            }
        }
    }

    private void printNumber(int i) {
        System.out.print(i);
    }

    public void even() throws InterruptedException {
        for (int i = 2; i <= n; i += 2) {
            even.acquire();
            printNumber(i);
            zero.release();
        }
    }

    public void odd() throws InterruptedException {
        for (int i = 1; i <= n; i += 2) {
            odd.acquire();
            printNumber(i);
            zero.release();
        }
    }

    public static void main(String[] args) {
        ZeroEvenOdd zeroEvenOdd = new ZeroEvenOdd(10);

        Thread t0 = new Thread(() -> {
            try {
                zeroEvenOdd.zero();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread t1 = new Thread(() -> {
            try {
                zeroEvenOdd.even();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                zeroEvenOdd.odd();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        t0.start();
        t1.start();
        t2.start();
    }
}

