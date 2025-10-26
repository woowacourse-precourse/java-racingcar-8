package racingcar.view;

public enum ViewMessage {
    CAR_NAME_INPUT_INFO("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    TRY_COUNT_INPUT_INFO("시도할 횟수는 몇 회인가요?"),
    WINNER_INFO("최종 우승자 : "),
    RACING_RESULT_INFO("\n실행 결과\n");

    private final String message;

    ViewMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
