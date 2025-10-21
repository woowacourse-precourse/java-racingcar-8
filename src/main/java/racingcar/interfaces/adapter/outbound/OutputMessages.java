package racingcar.interfaces.adapter.outbound;

public enum OutputMessages {
    RACING_CAR_NAME_PROMPT("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    RACING_CAR_MOVE_PROMPT("시도할 횟수는 몇 회인가요?"),
    RACING_DISPLAY("%s : %s%n"),
    RACING_WINNER_DISPLAY("최종 우승자 : %s%n");
    private final String message;

    OutputMessages(String message) {
        this.message = message;
    }

    public String getFormatObject(Object... obj) {
        return message.formatted(obj);
    }
}
