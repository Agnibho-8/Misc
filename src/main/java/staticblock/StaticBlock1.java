package staticblock;

class StaticBlock2 {

    protected static String name;

    static {
        name = "Agnibho";
        System.out.println(name);
        int age = 2; // can not be used
    }
}


class StaticBlock1 {
    public static void main(String[] args) {
        StaticBlock2.name = "Agni";
        System.out.println(StaticBlock2.name);
    }
}



