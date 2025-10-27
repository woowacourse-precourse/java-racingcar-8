package racingcar.constants;

public enum Messages {
    CAR_NAME_INPUT_FORMAT_ERROR("정해진 형식으로 자동차 이름을 입력해주세요. 공백은 불가합니다."),
    CAR_NAME_BLANK_ERROR("자동차 이름은 공백으로 이루어질 수 없습니다."),
    CAR_NAME_LENGTH_ERROR("자동차 이름은 최대 5자까지 가능합니다."),
    CARS_COUNT_ERROR("자동차 이름을 2대 이상 입력해주세요."),
    CARS_NAME_DUPLICATE_ERROR("자동차 이름이 중복되지 않게 해주세요."),
    ROUNDS_INPUT_FORMAT_ERROR("정해진 형식으로 시도 횟수를 입력해주세요. 공백은 불가합니다."),
    ROUNDS_INPUT_CHARACTER_ERROR("시도 횟수는 숫자(0-9)만 입력해주세요."),
    ROUNDS_POSITIVE_INTEGER_ERROR("시도 횟수는 자연수만 입력 가능합니다."),
    ;

    private final String message;

    Messages(String message) {
        this.message = message;

    }

    public String get() {
        return this.message;
    }
}
