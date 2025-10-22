package racingcar.view;

import java.util.List;

public class OutputView {

    public static final String RESULT_MESSAGE = "실행 결과";
    public static final String WINNER_MESSAGE = "최종 우승자 : ";
    public static final String STEP = "-";
    public static final String CAR_STATE_COLON = " : ";
    public static final String WINNER_DELIMITER = ", ";

    public void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }

    public void printCarState(String carName, int moveCount) {
        String state = STEP.repeat(moveCount);
        System.out.println(carName + CAR_STATE_COLON + state);
    }

    public void printBlankLine() {
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        String winnerNames = String.join(WINNER_DELIMITER, winners);
        System.out.println(WINNER_MESSAGE + winnerNames);
    }
}
