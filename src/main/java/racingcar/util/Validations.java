package racingcar.util;

import java.util.List;

public class Validations {

    public static void validateNames(List<String> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 하나 이상 입력해야 합니다.");
        }

        boolean invalid = names.stream()
                .anyMatch(name -> name == null || name.isBlank() || name.length() > 5);

        if (invalid) {
            throw new IllegalArgumentException("자동차 이름은 1~5자여야 하며 공백은 허용되지 않습니다.");
        }
    }

    public static void validateAttempts(int attempts) {
        if (attempts <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
    }
}
