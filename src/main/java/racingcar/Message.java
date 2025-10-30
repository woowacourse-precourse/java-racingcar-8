package racingcar;

public enum Message {

    CARNAMES_HEADER("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    ATTEMPT_COUNT_HEADER("시도할 횟수는 몇 회인가요?"),
    ROUND_RESULT_HEADER("\n실행 결과"),
    FINAL_WINNER("최종 우승자 : %s");

    private final String message;

    Message(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
