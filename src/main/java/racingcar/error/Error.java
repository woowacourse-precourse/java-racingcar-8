package racingcar.error;

public enum Error {
    EMPTY("입력값이 비어있습니다."),
    NONE_NUMERIC("게임횟수는 숫자로 입력해주세요"),
    OVER_LENGTH("자동차 이름은 최대 5글자까지 가능합니다."),
    BREAK_NAME_REGULAR("이름에 사용할 수 없는 문자가 들어가 있습니다."),
    OVER_PLAY_COUNT("게임 횟수는 500회를 초과할 수 없습니다. "),
    OVER_CAR_COUNT("자동차는 2대 이상 100대 이하로 생성할 수 있습니다."),
    DUPLICATE_NAME("중복된 이름이 있습니다.");

    private final String message;

    Error(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + message;
    }
}
