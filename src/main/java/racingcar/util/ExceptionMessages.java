package racingcar.util;

public enum ExceptionMessages {

    ERROR("[ERROR] : "),

    INPUT_EMPTY("빈 문자열이 입력되었습니다."),
    INPUT_NULL("null값이 입력되었습니다."),
    INPUT_WITHOUT_DELIMITER("구분자(,)로 이름을 구분해 입력해주세요."),

    CAR_NAME_EMPTY("빈 문자열 이름이 입력되었습니다."),
    CAR_NAME_NULL("null 이름이 입력되었습니다."),
    CAR_NAME_LONGER_THAN_MAXIMUM(String.format("%d자 초과 길이의 이름이 입력되었습니다.",
            Config.MAXIMUM_NAME_LENGTH.get())),
    CAR_NAME_CONTAINS_CONTROL_CHARACTER("제어 문자가 포함된 이름이 입력되었습니다."),

    ONLY_ONE_CAR("하나의 자동차만 입력되었습니다. 2개 이상의 이름을 입력해주세요."),

    RACE_NUMBER_WRONG_FORMAT("숫자 범위 내 문자가 입력되지 않았습니다."),
    RACE_NUMBER_UNDER_MINIMUM(String.format("최솟값 %d 미만의 값이 입력되었습니다.", Config.MINIMUM_RACE_NUMBER.get())),
    ;

    private final String message;

    ExceptionMessages(String message) {
        this.message = message;
    }

    public String get() {
        return message;
    }
}
