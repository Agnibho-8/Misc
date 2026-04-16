package dsa;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequent {
    public static void main(String[] args) {
        TopKFrequent topKFrequent = new TopKFrequent();
        int[] nums = new int[]{1, 2, 3, 1,2,1,2,1,2,3,1,3,2 , 4, 5, 6, 7, 8, 9, 10};
        int[] res = topKFrequent.topKFrequent(nums, 3);
        System.out.println(Arrays.toString(res));
    }
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
//            freq.put(num, freq.getOrDefault(num, 0) + 1);
            freq.merge(num, 1, Integer::sum);
        }
        PriorityQueue<Map.Entry<Integer, Integer>>  pq = new PriorityQueue<>(Comparator.comparing(Map.Entry::getValue));

        for(Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            pq.offer(entry);
            if (pq.size() > k) {
                pq.poll();
            }
        }
        return pq.stream()
                .mapToInt(Map.Entry::getKey)
                .toArray();
    }
}
