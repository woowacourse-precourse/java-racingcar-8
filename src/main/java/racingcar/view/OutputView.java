package racingcar.view;

import racingcar.domain.Car;
import java.util.List;

public class OutputView {
    private static final String EXECUTION_RESULT_MESSAGE = "실행 결과";
    private static final String WINNER_MESSAGE_PREFIX = "최종 우승자 : ";
    private static final String WINNER_DELIMITER = ", ";
    private static final String POSITION_DELIMITER = " : ";

    public static void printRoundResult(List<Car> cars) {
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            System.out.println(car.getName() + POSITION_DELIMITER + car.getPositionDisplay());
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        String result = String.join(WINNER_DELIMITER, winners);
        System.out.println(WINNER_MESSAGE_PREFIX + result);
    }

    public static void printExecutionResult() {
        System.out.println();
        System.out.println(EXECUTION_RESULT_MESSAGE);
    }
}

