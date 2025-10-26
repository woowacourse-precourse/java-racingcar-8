package racingcar.view;

import racingcar.domain.Car;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    private static final String RESULT_MESSAGE = "\n실행 결과";
    private static final String WINNER_MESSAGE = "최종 우승자 : ";
    private static final String POSITION_SYMBOL = "-";
    private static final String NAME_POSITION_FORMAT = "%s : %s";
    private static final String WINNER_DELIMITER = ", ";

    private OutputView() {
    }

    public static void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(formatCarStatus(car));
        }
        System.out.println();
    }

    private static String formatCarStatus(Car car) {
        String position = POSITION_SYMBOL.repeat(car.getPosition());
        return String.format(NAME_POSITION_FORMAT, car.getName(), position);
    }

    public static void printWinners(List<Car> winners) {
        String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(WINNER_DELIMITER));

        System.out.println(WINNER_MESSAGE + winnerNames);
    }
}
