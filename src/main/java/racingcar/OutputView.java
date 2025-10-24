package racingcar;

import java.util.List;

public class OutputView {
    private static final String RESULT_HEADER = "실행 결과";
    private static final String POSITION_FORMAT = "%s : %s";
    private static final String WINNER_PREFIX = "최종 우승자 : ";
    private static final String DELIMITER = ", ";

    public static void printResultHeader() {
        System.out.println(RESULT_HEADER);
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String positionBar = "-".repeat(car.getPosition());
            System.out.printf(POSITION_FORMAT, car.getName(), positionBar);
            System.out.println();
        }
        System.out.println();
    }

    public static void printWinenrs(List<String> winners) {
        System.out.print(WINNER_PREFIX);
        System.out.println(String.join(DELIMITER, winners));
    }
}
