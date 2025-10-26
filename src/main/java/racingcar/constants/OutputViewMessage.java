package racingcar.constants;

public enum OutputViewMessage {
    INPUT_CAR_NAME_GUIDANCE("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    INPUT_ROUND_COUNT_GUIDANCE("시도할 횟수는 몇 회인가요?"),
    PRINT_ROUND_RESULT_GUIDANCE("실행 결과"),
    PRINT_WINNER_PREFIX("최종 우승자 : ");

    private final String message;

    OutputViewMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
