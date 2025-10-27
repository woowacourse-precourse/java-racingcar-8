package racingcar.interfaces.adapter.outbound;

public enum ErrorMessages {

    CAR_NAME_LENGTH_ERROR("[ERROR] 이름 길이가 6이상 입니다 %s"),
    CAR_NAME_EMPTY_ERROR("[ERROR] 이름에는 공백이 들어갈 수가 없습니다"),
    CAR_NAME_DUPLICATE_ERROR("[ERROR] 중복된 이름이 존재합니다"),
    TRY_COUNT_INTEGER_ERROR("[ERROR] 자연수만 입력해주세요");
    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }
    public String formatObject(Object... objects) {
        return message.formatted(objects);
    }
}
