package concepts;

public class JavaPassByValue {
    public static void main(String[] args) {
        MyClass obj = new MyClass(10);
//        modifyObject(obj);
//        System.out.println(obj.getValue()); // Output: 20
        modifyObject2(obj);
        System.out.println(obj.getValue()); // Output: 10  // It would be 30, if Java was pass by reference
    }

    public static void modifyObject(MyClass obj) {
        obj.setValue(20);
    }

    public static void modifyObject2(MyClass obj) {
        obj = new MyClass(30);
    }
}

class MyClass {
    private int value;

    public MyClass(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}