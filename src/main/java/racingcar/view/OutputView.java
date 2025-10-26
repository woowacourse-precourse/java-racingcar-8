package racingcar.view;

import java.util.List;

public class OutputView {
    private static final String RESULT_MESSAGE = "실행 결과";
    private static final String RESULT_NAME_SEPARATOR = " : ";
    private static final String RESULT_FORWARD_SYMBOL = "-";
    private static final String WINNER_MESSAGE_PREFIX = "최종 우승자 : ";
    private static final String WINNER_MESSAGE_DELIMITER = ", ";

    // == 출력 메서드들 ==
    public void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }

    public void printWinners(List<String> winners) {
        System.out.println(formatWinners(winners));
    }

    public void printCarPosition(String carName, int position) {
        System.out.println(formatCarPosition(carName, position));
    }

    public void printBlankLine() {
        System.out.println();
    }

    // == 포맷팅 메서드들 ==
    private String formatWinners(List<String> winners) {
        return WINNER_MESSAGE_PREFIX + String.join(WINNER_MESSAGE_DELIMITER, winners);
    }

    private String formatCarPosition(String carName, int position) {
        return carName + RESULT_NAME_SEPARATOR + RESULT_FORWARD_SYMBOL.repeat(position);
    }

}
