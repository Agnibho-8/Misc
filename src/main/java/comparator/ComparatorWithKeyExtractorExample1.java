package comparator;

import com.agnibho.lambdas.copyconstructor.Person;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class ComparatorWithKeyExtractorExample1 {

    public static void main(String[] args) {
        Manus a = new Manus("8", 8);
        Manus p = new Manus("11", 11);

        System.out.println("\n************** Sort by String **************\n");
        System.out.println(isSorted(List.of(a, p), Manus::getName, true));
        System.out.println(isSorted(List.of(a, p), Manus::getName, false));

        System.out.println("\n************* Sort by Int ************\n");
        System.out.println(isSorted(List.of(a, p), Manus::getAge, true));
        System.out.println(isSorted(List.of(a, p), Manus::getAge, false));
    }

    private static <T, U extends Comparable> boolean isSorted(List<T> list, Function<T, U> keyExtractor, boolean isAscending) {
        Comparator<T> comparator = Comparator.comparing(keyExtractor);
        if (isAscending) {
            comparator = comparator.reversed();
        }

        for (int i = 0; i < list.size() - 1; i++) {
            T current = list.get(i);
            T next = list.get(i + 1);
            if (comparator.compare(current, next) < 0) {
                return false;
            }
        }
        return true;
    }
}


class Manus {
    String name;
    int age;

    public Manus(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
