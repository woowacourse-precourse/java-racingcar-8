package racingcar.domain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NameParser {
    private static final int MAX_NAME_LANGTH = 5;
    public static List<String> parseNames(String input) {
        List<String> names = Arrays.stream(input.trim().split("\\s*,\\s*"))
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .collect(Collectors.toList());

        validateNames(names);

        return names;
    }

    private static void validateNames(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 하나 이상 입력해야 합니다.");
        }

        for (String name :
                names) {
            if (name.length() > MAX_NAME_LANGTH) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
        }
    }
}
