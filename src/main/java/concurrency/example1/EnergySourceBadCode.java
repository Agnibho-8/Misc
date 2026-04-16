package concurrency.example1;

public class EnergySourceBadCode {
    private final long MAXLEVEL = 100;
    private long level = MAXLEVEL;
    
    private boolean keepRunning = true;

    public EnergySourceBadCode() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                replenish();
            }
        }).start();
    }

    private void replenish() {
        while (keepRunning) {
            System.out.println("Keep running " + Thread.currentThread());
            if (level < MAXLEVEL) level ++;

            try {
            Thread.sleep(1000);
            } catch (InterruptedException e){}
        }
    }

    public long getUnitsAvailable()  {
        return level;
    }

    public boolean useEnergy(final long units) {
        if (units > 0 && level >= units) {
            level -= units;
            return true;
        }
        return false;
    }

    public void stopEnerySource() {keepRunning = false;}
}


