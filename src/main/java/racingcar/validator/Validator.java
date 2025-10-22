package racingcar.validator;

public class Validator {

    public void validateCarNames(String carNames) {
        if (carNames.isBlank()) {
            throw new IllegalArgumentException("자동차 이름 입력값이 존재하지 않습니다.");
        }
    }

    public void validateAttempts(Integer attempts) {
        if (attempts <= 0) {
            throw new IllegalArgumentException("시도할 횟수는 자연수여야 합니다.");
        }
    }
}
