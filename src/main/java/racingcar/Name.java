package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Name {
    public static List<String> parseAndValidate(String input) {
        if (input == null) {
            throw new IllegalArgumentException("빈 입력");
        }

        String[] tokens = input.split(",");
        List<String> result = new ArrayList<>();

        for (int i = 0; i < tokens.length; i++) {
            String name = tokens[i].trim();
            validateSingle(name);
            result.add(name);
        }

        if (result.isEmpty()) {
            throw new IllegalArgumentException("자동차가 없음");
        }
        return result;
    }

    private static void validateSingle(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("빈 이름");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("이름은 5자 이하");
        }
    }
}

