package racingcar.constant;

public enum ErrorMessage {
    INVALID_INPUT("입력이 null, 빈 문자열이거나 공백으로만 이루어질 수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
