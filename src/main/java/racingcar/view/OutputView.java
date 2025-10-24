package racingcar.view;

import java.util.List;

public class OutputView {
    private static final String CAR_NAMES_INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_COUNT_INPUT_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String EXECUTION_RESULT_MESSAGE = "\n실행 결과";
    private static final String WINNER_PREFIX = "최종 우승자 : ";
    private static final String WINNER_DELIMITER = ", ";

    private OutputView() {
    }

    public static void printCarNamesInputMessage() {
        System.out.println(CAR_NAMES_INPUT_MESSAGE);
    }

    public static void printTryCountInputMessage() {
        System.out.println(TRY_COUNT_INPUT_MESSAGE);
    }

    // 실행 결과 메시지 출력
    public static void printExecutionResultMessage() {
        System.out.println(EXECUTION_RESULT_MESSAGE);
    }

    // 라운드별 실행 결과 출력
    public static void printRoundStatus(List<String> roundStatus) {
        for (String status : roundStatus) {
            System.out.println(status);
        }
        System.out.println();
    }

    // 최종 우승자 출력 (공동 우승자 처리 포함)
    public static void printWinners(List<String> winners) {
        String winnerNames = String.join(WINNER_DELIMITER, winners);
        System.out.println(WINNER_PREFIX + winnerNames);
    }
}
