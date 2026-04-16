package interfaceabstractclass;

public interface Intrfc {

    String field1 = "field in Interface";
    String m1();

    public default String m2() {
        return "private method defined within interface printing : " + field1;
    }

//    public default void setField() {
//        field1 = "new field"; // field in interface is by dedfault final
//    }
}
