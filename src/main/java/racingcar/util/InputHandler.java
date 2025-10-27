package racingcar.util;

import java.util.ArrayList;
import java.util.List;

public class InputHandler {
    public static List<String> splitByComma(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }
        String[] tokens = input.split(",");
        List<String> names = new ArrayList<>();
        for (String token : tokens) {
            names.add(token.trim());
        }

        return names;
    }

    public static void validateNames(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 하나 이상 입력해야 합니다.");
        }
        for (String name : names) {
            if (name.isEmpty()) {
                throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + name);
            }
        }
    }

    public static int parsePositiveInt(String countStr) {
        if (countStr == null) {
            throw new IllegalArgumentException("시도 횟수를 입력해야 합니다.");
        }

        try {
            int value = Integer.parseInt(countStr.trim());
            if (value <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
    }
}
