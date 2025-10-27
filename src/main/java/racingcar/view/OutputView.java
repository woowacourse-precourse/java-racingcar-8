package racingcar.view;


import racingcar.domain.Car;

import java.util.List;

public class OutputView {
    private static final String RESULT_HEADER = "\n실행 결과";
    private static final String NAME_POSITION_DELIMITER = " : ";
    private static final String POSITION_SYMBOL = "-";
    private static final String WINNER_MESSAGE = "최종 우승자 : ";
    private static final String WINNER_DELIMITER = ", ";

    public static void printResultHeader() {
        System.out.println(RESULT_HEADER);
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            printCarPosition(car);
        }
        System.out.println();
    }

    private static void printCarPosition(Car car) {
        String position = createPositionString(car.getPosition());
        System.out.println(car.getName() + NAME_POSITION_DELIMITER + position);
    }

    private static String createPositionString(int position) {
        return POSITION_SYMBOL.repeat(position);
    }

    public static void printWinners(List<String> winners) {
        String winnersText = String.join(WINNER_DELIMITER, winners);
        System.out.println(WINNER_MESSAGE + winnersText);
    }
}