package racingcar.exception;

public class InputValidator {
    public void validateCarNames(String carNames) {
        isIncludeBlankInCarName(carNames);
    }

    // 자동차 이름에 공백이 포함되어 있는지 검사
    private void isIncludeBlankInCarName(String name) {
        if (name.contains(" ")) {
            throw new IllegalArgumentException("자동차 이름에 공백이 포함될 수 없습니다.");
        }
    }
}
