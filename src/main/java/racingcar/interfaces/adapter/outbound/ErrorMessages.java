package racingcar.interfaces.adapter.outbound;

public enum ErrorMessages {
    NAME_LENGTH_ERROR("[ERROR] 이름 길이가 6이상 입니다 %s"),
    CAR_COUNT_INTEGER_ERROR("[ERROR] 자연수만 입력해주세요");
    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }
    public String formatObject(Object... objects) {
        return message.formatted(objects);
    }
}
