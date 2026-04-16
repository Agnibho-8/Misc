package random;

public class Rndm4 {
    public static void main(String[] args) {
        System.out.println(BOOL.F.label);
        System.out.println(BOOL.T.label);
        System.out.println(BOOL.F);
        System.out.println(BOOL.T);
    }
}

enum BOOL{
    T("True"),
    F("False");

    final String label;

    BOOL(String label) {
        this.label = label;
    }
}
