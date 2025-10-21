package racingcar.view;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.car.Car;

public class OutputView {

    private static final String RESULT_TITLE = "실행 결과";
    private static final String WINNER_OUTPUT = "최종 우승자 : ";

    public static void printResultTitle() {
        System.out.println();
        System.out.println(RESULT_TITLE);
    }

    public static void printWinners(final List<Car> winners) {
        final String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(","));

        System.out.println(WINNER_OUTPUT + winnerNames);
    }
}
