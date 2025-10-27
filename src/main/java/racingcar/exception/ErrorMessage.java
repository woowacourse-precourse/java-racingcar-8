package racingcar.exception;

public enum ErrorMessage {
    // Car Name
    INVALID_CAR_NAME_EMPTY("자동차 이름은 비어있을 수 없습니다."),
    INVALID_CAR_NAME_LENGTH("자동차 이름은 5자 이하여야 합니다."),
    INVALID_CAR_NAME_CONTAINS_COMMA("자동차 이름에는 쉼표가 포함될 수 없습니다."),
    
    // Race
    INVALID_RACE_CAR_NAME_DUPLICATE("중복된 자동차 이름은 사용할 수 없습니다."),
    
    // Attempt Count
    INVALID_ATTEMPT_COUNT_FORMAT("시도 횟수는 0 ~ 2,147,483,647 사이의 정수로 입력해주세요."),
    INVALID_ATTEMPT_COUNT_RANGE("시도 횟수는 음수가 될수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return message;
    }
}
