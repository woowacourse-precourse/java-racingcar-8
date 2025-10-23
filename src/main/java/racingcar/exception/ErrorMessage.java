package racingcar.exception;

public enum ErrorMessage {
    // 사용자 입력값 검사
    INPUT_NULL_ERROR("입력이 비어있습니다."),
    INVALID_START_CHAR(",가 아닌 문자로 시작해야합니다"),
    INVALID_END_CHAR(",가 아닌 문자로 끝나야합니다"),
    NOT_INTEGER_TRY_NUMBER("시도 횟수는 숫자여야합니다"),
    OUT_OF_RANGE_ERROR("입력 가능한 범위를 초과하였습니다."), //(자동차 개수, 이동하는 값)

    // 자동차 도메인 검사
    TOO_LONG_CAR_NAME("자동차 이름은 5자 이하만 가능합니다."),
    NOT_UNIQUE_CAR_NAME("동일한 자동차 이름은 사용할 수 없습니다."),
    NOT_BLANK_CAR_NAME("자동차 이름은 공백일 수 없습니다."),
    NOT_NULL_CAR_NAME("자동차는 null일 수 없습니다."),
    INVALID_FORMAT_CAR_NAME("자동차 이름이 올바르지 않습니다.");


    private final String message;
    ErrorMessage(String message){
        this.message=message;
    }

    public final String getMessage(){
        return message;
    }
}
