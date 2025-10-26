package racingcar.util;

import java.util.Arrays;
import java.util.List;

public class Parser {

    private static final String DELIMITER = ",";
    private static final String COUNT_NOT_NUMBER = "시도 횟수는 숫자로 입력해주세요.";
    private static final String COUNT_NOT_POSITIVE = "시도 횟수는 양수로 입력해주세요.";

    public List<String> parseCarNames(String inputCarNames) {
        return Arrays.stream(inputCarNames.split(DELIMITER))
                .map(String::trim)
                .toList();
    }

    public int parseCount(String count) {
        validateCount(count);
        return Integer.parseInt(count);
    }

    private void validateCount(String count) {
        try {
            validatePositiveCount(Integer.parseInt(count));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(COUNT_NOT_NUMBER);
        }
    }

    private void validatePositiveCount(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException(COUNT_NOT_POSITIVE);
        }
    }
}
