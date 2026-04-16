package comparator;

import java.util.Iterator;
import java.util.List;


public class ComparatorExample1 {
    public static void main(String[] args) {
        String eight = "8";
        String eleven = "11";
        System.out.println(isSorted(List.of(eight,eleven)));
        System.out.println(isSorted(List.of(eleven, eight)));

        System.out.println(isSorted(List.of(8,11)));
        System.out.println(isSorted(List.of(11, 8)));
    }
    public static <T extends Comparable> boolean isSorted(List<T> list) {
        if (isEmpty(list) || list.size() == 1) {
            return true;
        }

        Iterator<T> iterator = list.iterator();
        T current, previous = iterator.next();
        while (iterator.hasNext()) {
            current = iterator.next();
            if (previous.compareTo(current) > 0) {
                return false;
            }
            previous = current;
        }
        return true;
    }

    private static <T> boolean isEmpty(List<T> list) {
        return list == null || list.isEmpty();
    }

}
