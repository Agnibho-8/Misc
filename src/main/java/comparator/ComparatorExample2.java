package comparator;

public class ComparatorExample2 {
    public static void main(String[] args) {
        String eight = "8";
        String eleven = "11";
        System.out.println(eight.compareTo(eleven)); // prints a value greater than 0
        System.out.println(eleven.compareTo(eight)); // prints a value less than 0

        System.out.println(Integer.compare(8, 11)); // prints a value less than 0
        System.out.println(Integer.compare(11, 8)); // prints a value greater than 0

        System.out.println("11.0.8".compareTo("11.0.9"));
        System.out.println("11.0.9".compareTo("11.0.10"));

    }
}
