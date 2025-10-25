package racingcar.enums;

public enum Hint {

    GET_CAR_NAME("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    GET_TOTAL_MOVE_COUNT("시도할 횟수는 몇 회인가요?"),
    PRINT_EXECUTE_RESULT("\n실행 결과\n"),
    PRINT_WINNERS("최종 우승자 : ");

    private final String text;

    Hint(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }

    public String text() {
        return text;
    }
}
