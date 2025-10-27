package racingcar.io;

public enum Message {

    REQUEST_CAR_NAMES_MESSAGE("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    REQUEST_TRY_COUNT_MESSAGE("시도할 횟수는 몇 회인가요?"),

    RENDER_ROUND_HISTORY_MESSAGE("\n실행 결과"),
    RENDER_WINNER_MESSAGE("최종 우승자 : ")
    ;

    private final String displayText;

    Message(String displayText) {
        this.displayText = displayText;
    }

    public String getDisplayText() {
        return displayText;
    }
}
