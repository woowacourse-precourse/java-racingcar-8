package racingcar.enums;

public enum ExceptionMessages {
    INVALID_CAR_NAME_LENGTH("자동차 이름은 1자 이상 5자 이하이어야 합니다."),
    DUPLICATE_CAR_NAME("자동차 이름은 중복될 수 없습니다.");

    private final String message;

    ExceptionMessages(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
