package dsa;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class SortMapByValue {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 21);
        map.put("b", 12);
        map.put("c", 880);
        map.put("d", 0);
        map.put("e", 110);

        System.out.println(map);

        map = sortMapByValue(map);
        System.out.println(map);


    }

    public static Map<String, Integer> sortMapByValue(Map<String, Integer> map){
        Map<String, Integer> sortedMap = map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        return sortedMap;
    }
}
