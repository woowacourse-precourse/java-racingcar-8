package racingcar.errorCode;

/**
 * 예외 발생 시 전달할 메시지를 저장하는 ENUM
 */
public enum Errorcode {
    INVALID_CAR_NAME_LENGTH("자동차 이름은 1자 이상 5자 이하여야 합니다."),
    DUPLICATE_CAR_NAME("자동차 이름은 중복되면 안됩니다."),
    INVALID_INPUT("입력할 횟수는 양수여야 합니다.");


    private final String message;

    Errorcode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
