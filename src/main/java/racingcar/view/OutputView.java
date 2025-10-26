package racingcar.view;

import java.util.List;
import racingcar.snapshot.CurrentRaceStatus;

public class OutputView {
    private static final String ROUND_RESULT_OUTPUT_MESSAGE = "실행 결과";
    private static final String WINNER_OUTPUT_MESSAGE = "최종 우승자 : ";
    private static final String DELIMITER = ",";

    public void PrintRoundResultMessage() {
        System.out.println("\n" + ROUND_RESULT_OUTPUT_MESSAGE);
    }

    public void printCurrentRaceStatus(CurrentRaceStatus currentStatus) {
        currentStatus.statuses()
                .forEach(status -> System.out.println(status.format()));
        System.out.println();
    }

    public void printWinner(List<String> winners) {
        String result = WINNER_OUTPUT_MESSAGE + String.join(DELIMITER, winners);
        System.out.println();
    }
}
