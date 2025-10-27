package racingcar.view;

import racingcar.domain.Car;
import java.util.List;

public class OutputView {
    private static final String POSITION_MARKER = "-";
    private static final String WINNER_DELIMITER = ", ";

    public static void printRoundResult(List<Car> cars) {
        cars.forEach(System.out::println);
        System.out.println();
    }

    public static void printExecutionResult() {
        System.out.println("\n실행 결과");
    }

    public static void printWinners(List<String> winners) {
        String winnerText = String.join(WINNER_DELIMITER, winners);
        System.out.println("최종 우승자 : " + winnerText);
    }
}