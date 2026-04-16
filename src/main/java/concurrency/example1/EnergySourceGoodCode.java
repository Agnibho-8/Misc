package concurrency.example1;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class EnergySourceGoodCode {
    private final long MAXLEVEL = 100;
    private long level = MAXLEVEL;

    private static final ScheduledExecutorService replenishTimer =
            Executors.newScheduledThreadPool(10,
                (Runnable r) -> {
                    Thread thread = new Thread(r);
                    thread.setDaemon(true);
                    return thread;
                });

    private ScheduledFuture<?> replenishTask;

    private EnergySourceGoodCode() {}

    public static EnergySourceGoodCode create() {
        final EnergySourceGoodCode energySourceGoodCode = new EnergySourceGoodCode();
        energySourceGoodCode.init();
        return energySourceGoodCode;
    }

    private void init() {
        replenishTask = replenishTimer.scheduleAtFixedRate(() -> replenish(),
                0, 1, TimeUnit.SECONDS);
    }

    private void replenish() {
        System.out.println("Inside replenish method");
        System.out.println("Keep running " + Thread.currentThread());
        if (level < MAXLEVEL) {
            level++;
        }
    }

    public long getUnitsAvailable() {
        return level;
    }

    public boolean useEnergy(final long units) {
        if (units > 0 && level >= units) {
            level -= units;
            return true;
        }
        return false;
    }

    public void stopEnerySource() {
        replenishTask.cancel(false);
    }

    public static void shutdown() {
        replenishTimer.shutdown();
    }
}
