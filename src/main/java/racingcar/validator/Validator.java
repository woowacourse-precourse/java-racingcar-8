package racingcar.validator;

public class Validator {

    public void validateCarNames(String carNames) {
        if (carNames.isBlank()) {
            throw new IllegalArgumentException("자동차 이름 입력값이 존재하지 않습니다.");
        }
    }
}
