package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {

    private static final String RESULT_MESSAGE = "실행 결과";
    private static final String COLON = " : ";
    private static final String HYPHEN = "-";

    private static final String WINNER_MESSAGE = "최종 우승자";
    private static final String COMMA = ", ";

    private OutputView() {
    }

    public static void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }

    public static void printOneRoundStatus(List<Car> cars) {
        cars.forEach(OutputView::printCarStatus);
        printEmptyLine();
    }

    public static void printCarStatus(Car car) {
        System.out.println(car.getName() + COLON + HYPHEN.repeat(car.getPosition()));
    }

    public static void printWinner(List<String> winners) {
        System.out.println(WINNER_MESSAGE + COLON + String.join(COMMA, winners));
    }

    public static void printEmptyLine() {
        System.out.println();
    }
}
