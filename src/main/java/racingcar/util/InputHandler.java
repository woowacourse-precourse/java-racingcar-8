package racingcar.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputHandler {
    public static List<String> splitByComma(String input) {
        return Arrays.stream(input.split(",")).toList();
    }

    public static void validateNames(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 하나 이상 입력해야 합니다.");
        }
    }

    public static Integer parsePositiveInt(String countStr) {
        if (countStr == null) {
            throw new IllegalArgumentException("시도 횟수를 입력해야 합니다.");
        }

        try {
            Integer value = Integer.valueOf(countStr.trim());
            if (value <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
    }
}
