package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Validator {
    public static List<String> validateAndParseNames(String inputString) {
        if (inputString == null || inputString.isEmpty()) {
            throw new IllegalArgumentException("이름을 입력해주세요.");
        }

        List<String> names = Arrays.stream(inputString.split(","))
                .collect(Collectors.toList());

        for (String name : names) {
            if (name == null || name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException("각 이름은 1글자 이상, 5글자 이하여야 합니다.");
            }
        }

        return names;
    }

    public static int validateAttempts(String inputAttempts) {
        if (inputAttempts == null || inputAttempts.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 입력해주세요.");
        }

        int attempts;

        try {
            attempts = Integer.parseInt(inputAttempts);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }

        if (attempts < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }

        return attempts;
    }
}
