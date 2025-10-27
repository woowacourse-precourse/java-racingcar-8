package racingcar.util;

import java.util.List;

public class ListUtil {

    public static List<String> filterEmptyElements(List<String> list) {
        return list.stream()
                .filter((e) -> !e.isEmpty())
                .toList();
    }

    public static List<String> trimElements(List<String> list) {
        return list.stream()
                .map(String::trim)
                .toList();
    }
}
