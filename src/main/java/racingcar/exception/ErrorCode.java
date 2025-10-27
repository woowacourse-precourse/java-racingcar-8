package racingcar.exception;

public enum ErrorCode {

    INVALID_CAR_NAME("잘못된 자동차 이름 형식"),
    INVALID_MAX_ROUND("잘못된 시도 횟수 입력"),
    INVALID_INT_FORMAT("잘못된 Int 형식"),
    NULL_OR_EMPTY_CARS("자동차가 존재하지 않음"),
    DUPLICATED_CAR_NAME("중복된 자동차 이름");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
