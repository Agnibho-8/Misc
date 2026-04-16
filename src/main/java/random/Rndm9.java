package random;

public class Rndm9 {

    private Rndm10 rndm10;

    public Rndm9(Rndm10 rndm10) {
        this.rndm10 = rndm10;
    }

    public Rndm10 getRndm10() {
        return rndm10;
    }

    public static void main(String[] args) {
        Rndm10 rndm10 = new Rndm10("first one");
        Rndm9 rndm9 = new Rndm9(rndm10);

        System.out.println(rndm9.getRndm10().getMsg());

        rndm10 = new Rndm10("Updated");
        System.out.println(rndm9.getRndm10().getMsg());
    }
}
