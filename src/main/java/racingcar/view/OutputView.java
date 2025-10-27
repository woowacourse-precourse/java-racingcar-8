package racingcar.view;

import java.util.List;

public class OutputView {
    private static final String EXECUTION_RESULT_MESSAGE = "실행 결과";
    private static final String CAR_STATUS_FORMAT = "%s : %s";
    private static final String WINNER_MESSAGE_PREFIX = "최종 우승자 : ";
    private static final String WINNER_SEPARATOR = ", ";
    private static final String POSITION_MARKER = "-";

    public static void printExecutionResult() {
        System.out.println(EXECUTION_RESULT_MESSAGE);
    }

    public static void printRaceResult(List<String> carNames, List<Integer> positions) {
        for (int i = 0; i < carNames.size(); i++) {
            String carStatus = formatCarStatus(carNames.get(i), positions.get(i));
            System.out.println(carStatus);
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        String winnerNames = String.join(WINNER_SEPARATOR, winners);
        System.out.println(WINNER_MESSAGE_PREFIX + winnerNames);
    }

    private static String formatCarStatus(String name, int position) {
        String positionDisplay = POSITION_MARKER.repeat(position);
        return String.format(CAR_STATUS_FORMAT, name, positionDisplay);
    }
}