package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputParser {
    public static List<String> parseCarNames(String input) {
        if (input == null || input.isEmpty()) {
            return List.of("");
        }

        List<String> result = new ArrayList<>();
        try {
            // 기본 구분자 , 처리
            String[] numbers = input.split(",");
            result.addAll(Arrays.asList(numbers));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
        return result;
    }

    public static Integer parseAttemptCount(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }
}
