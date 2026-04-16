package generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class PECS {

    public static void main(String[] args) {
        //PRODUCER
        List<Integer> integerList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Long> longList = List.of(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L);
        List<Double> doubleList = List.of(1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0);

        sum(integerList);
        sum(longList);
        sum(doubleList);
        //What is not allowed?
        List<? extends Number> numberList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
//        numberList.add(10); //Not allowed
        numberList.add(null);

        //
        System.out.println("A list of Numbers can have any subtype");
        List<Number> numberList2 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        numberList2.add(10L); numberList2.add(2.9);
        numberList2.stream().forEach(System.out::println);

        //CONSUMER
        addToList(integerList);
        addToList(numberList2);

        //read
        List<? super Integer> list = new ArrayList<Number>();
        Object x = list.get(0); // only Object is safe
    }

    private static double sum(List<? extends Number> numbers) {
        int sum = 0;
        for (Number number : numbers) {
            sum += number.doubleValue();
        }
        return sum;
    }

    private static void addToList(List<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);
    }

    //THE CLASSIC EXAMPLE
    public static <T> void copy(List<? super T> dest, List<? extends T> src) {
        for (T item : src) {
            dest.add(item);
        }
    }
}
