package racingcar.message;

public enum OutputMessage {
    INPUT_GUIDE_CAR_NAME("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    INPUT_GUIDE_TRY_COUNT("시도할 횟수는 몇 회인가요?"),
    OUTPUT_RESULT_TITLE("실행 결과"),
    FINAL_WINNER_MESSAGE("최종 우승자 : ");


    private final String message;

    OutputMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
