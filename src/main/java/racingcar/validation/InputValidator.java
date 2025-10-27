package racingcar.validation;

import java.util.Arrays;
import java.util.List;
import racingcar.util.StringUtil;

public class InputValidator {

    public List<String> validateCarNames(String input) {
        if (!StringUtil.hasText(input)) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }

        String[] tokens = input.split(",");
        List<String> names = Arrays.stream(tokens)
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .toList();

        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }

        return names;
    }

    public int validateTryCount(String input) {
        if (!StringUtil.hasText(input)) {
            throw new IllegalArgumentException("시도 횟수를 입력해야 합니다.");
        }

        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("시도 횟수는 0 이상의 정수여야 합니다.");
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("입력한 숫자가 너무 큽니다.");
        }
    }
}
