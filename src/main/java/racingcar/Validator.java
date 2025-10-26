package racingcar;

import java.util.Arrays;
import java.util.List;

public class Validator {

    private static final String CARNAMES_DELIMITER = ",";
    private static final String CARNAMES_PATTERN = "^[a-z]+$";
    private static final String ATTEMPT_COUNT_PATTERN = "\\d+";
    private static final int ATTEMPT_COUNT_MIN = 1;
    private static final int ATTEMPT_COUNT_MAX = 100;

    public static List<String> validateCarNames(String carNames) {
        validateEmptyOrNull(carNames);
        List<String> carEntry = validateInvalidCharacters(carNames);
        validateCarNamesCount(carEntry);
        validateCarNamesLength(carEntry);

        return carEntry;
    }

    public static int validateAttemptCount(String attemptCount) {
        validateEmptyOrNull(attemptCount);
        validateIsNumeric(attemptCount);
        int count = Integer.parseInt(attemptCount);
        validateAttemptCountRange(count);
        return count;
    }

    private static void validateEmptyOrNull(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("값을 입력해주세요.");
        }
    }

    private static List<String> validateInvalidCharacters(String carNames) {
        List<String> carEntry = Arrays.stream(carNames.split(CARNAMES_DELIMITER)).toList();

        if (!carEntry.stream().allMatch(name -> name.matches(CARNAMES_PATTERN))) {
            throw new IllegalArgumentException("자동차 이름으로 공백을 제외한 알파벳 소문자(a-z)를, 구분자로 쉼표(,)를 사용해주세요.");
        }

        return carEntry;
    }

    private static void validateCarNamesCount(List<String> carEntry) {
        if (carEntry.size() > 20) {
            throw new IllegalArgumentException("참가 가능한 자동차는 1대 이상 20대 이하입니다.");
        }
    }

    private static void validateCarNamesLength(List<String> carEntry) {
        if (carEntry.stream().anyMatch(name -> name.length() > 5)) {
            throw new IllegalArgumentException("자동차 이름의 길이는 5자 이하로 작성해주세요.");
        }
    }

    private static void validateIsNumeric(String attemptCount) {
        if (!attemptCount.matches(ATTEMPT_COUNT_PATTERN)) {
            throw new IllegalArgumentException("시도 횟수로 정수를 입력해주세요.");
        }
    }

    private static void validateAttemptCountRange(int count) {
        if (count > ATTEMPT_COUNT_MAX || count < ATTEMPT_COUNT_MIN) {
            throw new IllegalArgumentException("시도 횟수는 1회 이상 100회 이하로 작성해주세요.");
        }
    }
}
