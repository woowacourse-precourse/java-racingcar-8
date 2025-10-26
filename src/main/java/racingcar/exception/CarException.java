package racingcar.exception;

public enum CarException implements ExceptionCode {

    NAME_CANNOT_BE_BLANK("자동차 이름은 공백이거나 비어있을 수 없습니다."),
    NAME_CANNOT_EXCEED_MAX_LENGTH("자동차 이름은 %d자를 초과할 수 없습니다."),
    NAME_CONTAINS_INVALID_CHARACTERS("자동차 이름은 한글 또는 알파벳만 사용 가능합니다. (특수문자, 숫자, 공백 포함 불가)"),
    DUPLICATE_NAME("자동차 이름은 중복될 수 없습니다.")
    ;

    private final String errorMessage;

    CarException(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getErrorMessage() {
        return errorMessage;
    }
}
