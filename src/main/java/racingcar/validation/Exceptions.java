package racingcar.validation;

public enum Exceptions {
    CAR_NAME_TOO_LONG("이름은 5자리 이하로 입력해주세요."),
    NOT_ENOUGH_CARS("자동차는 2대 이상 입력해주세요.");

    private final String message;

    Exceptions(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
