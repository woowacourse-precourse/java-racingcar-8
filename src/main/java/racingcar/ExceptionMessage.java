package racingcar;

public enum ExceptionMessage {

    YOU_NEED_INPUT_VALUES("값을 입력해주세요."),
    INVALID_CARNAMES_PATTERN("자동차 이름으로 공백을 제외한 알파벳 소문자(a-z)를, 구분자로 쉼표(,)를 사용해주세요."),
    INVALID_CARNAMES_COUNT("참가 가능한 자동차는 1대 이상 20대 이하입니다."),
    INVALID_CARNAMES_LENGTH("자동차 이름의 길이는 5자 이하로 작성해주세요."),
    INVALID_ATTEMPT_COUNT_PATTERN("시도 횟수로 정수를 입력해주세요."),
    INVALID_ATTEMPT_COUNT_RANGE("시도 횟수는 1회 이상 100회 이하로 작성해주세요.");


    private final String exceptionMessage;

    ExceptionMessage(String exceptionMessage) {
        this.exceptionMessage = exceptionMessage;
    }

    public String getExceptionMessage() {
        return exceptionMessage;
    }
}
