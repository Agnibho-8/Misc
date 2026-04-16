package interfaceabstractclass;

public class Main {
    public static void main(String[] args) {
        Intrfc intrfc = () -> "method1 in interface";
        System.out.println(intrfc.m1());
        System.out.println(intrfc.m2());

        AbstrctClass abstrctClass = new AbstrctClass() {
            @Override
            String m1() {
                return "Method 1 from AbstrctClass";
            }
        };
        System.out.println(abstrctClass.m1());
        System.out.println(abstrctClass.m2());

        System.out.println("fields in Interface is by default public, static and final ");
        System.out.println(Intrfc.field1);

        StringBuffer stringBuffer = new StringBuffer();

    }
}
