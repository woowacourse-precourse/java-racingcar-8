package racingcar.util;

public enum Constants {

    NAME_INPUT_MESSAGE("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    RACE_NUMBER_INPUT_MESSAGE("시도할 횟수는 몇 회인가요?"),

    RACE_RESULT_MESSAGE("실행 결과"),
    NAME_RESULT_SEPARATOR(" : "),
    MOVEMENT_SIGN("-"),
    WINNERS_MESSAGE("최종 우승자"),
    ;

    private final String value;

    Constants(String value) {
        this.value = value;
    }

    public String get() {
        return value;
    }
}
