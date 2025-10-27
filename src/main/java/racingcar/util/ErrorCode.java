package racingcar.util;

public enum ErrorCode {
    NAME_IS_BLANK("이름은 비어 있을 수 없습니다."),
    NAME_EXCEEDS_MAX_LENGTH("이름은 %d자를 초과할 수 없습니다."),
    INVALID_ATTEMPTS_COUNT("시도 횟수는 %d 이상이어야 합니다.");

    private final String message;

    ErrorCode(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}
