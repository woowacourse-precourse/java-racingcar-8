package racingcar.enums;

public enum ErrorMessage {

    NAME_IS_BLANK("이름은 공백일 수 없습니다."),
    NAME_OVER_FIVE("이름은 최대 다섯 글자까지만 가능합니다."),
    NUM_NOT_POSITIVE("자동차가 이동할 횟수는 양의 정수여야 합니다."),
    NUM_CONTAINS_CHAR("자동차가 이동할 횟수는 숫자로만 이루어져야 합니다.");


    private final static String PREFIX = "[ERROR] ";
    private final String message;

    public String getMessage() {
        return message;
    }

    ErrorMessage(String message) {
        this.message = PREFIX + message;
    }
}
