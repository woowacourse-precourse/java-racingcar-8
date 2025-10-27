package racingcar.support;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class NameParser {
    private NameParser() {}

    public static List<String> parseCsv(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력이 null입니다.");
        }
        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }
        return names;
    }
}