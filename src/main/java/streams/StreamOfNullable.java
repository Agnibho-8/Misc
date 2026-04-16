package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamOfNullable {
    public static void main(String[] args) {
//        List<String> list = List.of("Agnibho");
        List<String> list = null;
        List<String> allcaps = Optional.ofNullable(list).stream()
                .map(l -> l.stream()
                        .map(e -> e.toUpperCase())
                        .collect(Collectors.toList()))
                .findFirst().orElse(new ArrayList<>());

        System.out.println(allcaps);
    }
}
