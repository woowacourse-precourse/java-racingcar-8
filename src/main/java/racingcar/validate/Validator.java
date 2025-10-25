package racingcar.validate;

public class Validator {

    public static void validateCarName(String carName) {
        if (carName.length() > 5 || carName.isEmpty()) {
            throw new IllegalArgumentException("입력값은 빈 문자열이거나 공백일 수 없으며, 5글자를 초과할 수 없습니다.");
        }
    }

    public static void validateAttemptCount(String inputAttemptCount) {
        try {
            int attemptCount = Integer.parseInt(inputAttemptCount);
            if (attemptCount <= 0) {
                throw new IllegalArgumentException("시도 횟수는 0보다 큰 정수여야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력할 수 있습니다.");
        }
    }
}
