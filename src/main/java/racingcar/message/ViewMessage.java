package racingcar.message;

public enum ViewMessage {

    CAR_NAME_REQUEST_MESSAGE("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)",false),
    ROUND_COUNT_REQUEST_MESSAGE("시도할 횟수는 몇 회인가요?",false),
    PROCESS_MESSAGE(System.lineSeparator() + "실행 결과", false),
    ROUND_RESULT_MESSAGE("%s" + System.lineSeparator(),true),
    GAME_RESULT_MESSAGE("최종 우승자 : %s", true);

    private final String message;
    private final boolean isFormatted;

    ViewMessage(String message, boolean isFormatted) {
        this.message = message;
        this.isFormatted = isFormatted;
    }

    public String getMessage() {
        return message;
    }

    public String getMessage(String... messages) {
        if (isFormatted) {
            return String.format(message, messages);
        }
        return message;
    }

}
