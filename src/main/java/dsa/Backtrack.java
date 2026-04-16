package dsa;

import java.util.ArrayList;
import java.util.List;

public class Backtrack {
    public static void main(String[] args) {
        int[] ar = {1, 2, 3};
        backtrackRecursive(ar, 0, new ArrayList<>());
        System.out.println("--------");
        backtrackLoop(ar, 0, new ArrayList<>());
    }

    private static void backtrackRecursive(int[] ar, int st, List<Integer> curr) {
        if (st == ar.length) {
            curr.stream().forEach(a -> System.out.print(a + " "));
            System.out.println();
            return;
        }
        backtrackRecursive(ar, st + 1, curr);
        curr.add(ar[st]);
        backtrackRecursive(ar, st + 1, curr);
        curr.remove(curr.size() - 1);
    }

    private static void backtrackLoop(int[] ar, int st, List<Integer> curr) {
        curr.stream().forEach(a -> System.out.print(a + " "));
        System.out.println();
        for (int i = st; i < ar.length; i++) {
            curr.add(ar[i]);
            backtrackLoop(ar, i + 1, curr);
            curr.remove(curr.size() - 1);
        }
    }
}
