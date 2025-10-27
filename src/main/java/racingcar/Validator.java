package racingcar;

import java.util.List;

public class Validator {

    public static void validateCarNames(List<String> carNames) {
        for (String name : carNames) {
            String trimmed = name.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("[ERROR] 자동차 이름은 비어 있을 수 없습니다.");
            }
            if (trimmed.length() > 5) {
                throw new IllegalArgumentException("[ERROR] 자동차 이름은 5자 이하만 가능합니다.");
            }
        }
    }

    public static void validateTryCount(int tryCount) {
        if (tryCount <= 0) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public static int parseTryCount(String input) {
        try {
            int count = Integer.parseInt(input);
            validateTryCount(count);
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 숫자만 입력 가능합니다.");
        }
    }
}
