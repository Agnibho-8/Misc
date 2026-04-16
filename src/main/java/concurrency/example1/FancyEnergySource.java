package concurrency.example1;

public class FancyEnergySource {
    public static void main(String[] args) throws InterruptedException {
//        EnergySourceBadCode energySourceBadCode = new EnergySourceBadCode();
//        Thread.sleep(10000);
//        energySourceBadCode.stopEnerySource();
//        System.out.println("Stopped energy source" + Thread.currentThread());


        /// After improvements
        EnergySourceGoodCode energySourceGoodCode = EnergySourceGoodCode.create();
    }
}
