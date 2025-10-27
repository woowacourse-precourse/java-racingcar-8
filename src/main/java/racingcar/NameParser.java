package racingcar;

import java.util.ArrayList;
import java.util.List;

public final class NameParser {

    private static final int MAX_NAME_LEN = 5;

    private NameParser() {
    }

    public static List<String> parseNames(String input) {
        validateNotEmpty(input);

        String[] tokens = input.split(",");
        List<String> result = new ArrayList<>();

        for (String raw : tokens) {
            String name = raw.trim();
            validateSingleName(name);
            result.add(name);
        }
        return result;
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 자동차 이름을 입력하세요.");
        }
    }

    private static void validateSingleName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 빈 이름은 허용되지 않습니다.");
        }
        if (name.length() > MAX_NAME_LEN) {
            throw new IllegalArgumentException("[ERROR] 이름은 5자 이하여야 합니다: " + name);
        }
    }
}
