package racingcar.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.PatternSyntaxException;

public class InputValidator {
    public List<String> parseAndValidateCarNames(String carNames) {
        if (carNames == null || carNames.isBlank()) {
            throw new IllegalArgumentException("입력값이 없습니다.");
        }

        try {
            return parseCarNames(carNames);
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("입력 형식이 올바르지 않습니다.");
        }
    }

    private List<String> parseCarNames(String carNames) {
        List<String> validateNames = new ArrayList<>();

        for (String carName : carNames.split(",")) {
            if (carName.length() > 5 || carName.isEmpty()) {
                throw new IllegalArgumentException("입력 글자수가 올바르지 않습니다.");
            }
            validateNames.add(carName);
        }
        return validateNames;
    }

    public int validateAttemptCount(String attemptCount) {
        if (attemptCount == null || attemptCount.isBlank()) {
            throw new IllegalArgumentException("시도 횟수를 입력하세요.");
        }

        try {
            return Integer.parseInt(attemptCount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("입력 형식이 올바르지 않습니다.");
        }
    }
}
