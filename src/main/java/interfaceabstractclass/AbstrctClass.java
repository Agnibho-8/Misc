package interfaceabstractclass;

public abstract class AbstrctClass {

    private String field1 = "field in AbstrctClass";
    abstract String m1();

    String m2() {
        return "private method defined within AbstrctClass printing :  " + field1;
    }
}
