package racingcar.view;

import java.util.List;

public class OutputView {

    private static final String EXECUTION_RESULT_MESSAGE = "실행 결과";
    private static final String WINNER_PREFIX = "최종 우승자 : ";

    public void printExecutionResultMessage() {
        System.out.println(EXECUTION_RESULT_MESSAGE);
    }

    public void printRoundResult(List<List<String>> roundResults) {
        for (List<String> roundStatus : roundResults) {
            for (String line : roundStatus) {
                System.out.println(line);
            }
            System.out.println();
        }
    }

    public void printWinners(List<String> winners) {
        String joined = String.join(", ", winners);
        System.out.println(WINNER_PREFIX + joined);
    }
}
