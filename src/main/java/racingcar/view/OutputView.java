package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    private static final String HEADER_ROUND_RESULT = "\n실행 결과";
    private static final String DELIMITER_CAR_POSITION = " : ";
    private static final String MARKER_POSITION = "-";
    private static final String DELIMITER_WINNERS = ", ";
    private static final String PREFIX_WINNERS = "최종 우승자 : ";

    public static void printRoundHeader() {
        System.out.println(HEADER_ROUND_RESULT);
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.print(car.getName() + DELIMITER_CAR_POSITION);
            printPosition(car.getPosition());
            System.out.println();
        }
        System.out.println();
    }

    private static void printPosition(int position) {
        for (int i = 0; i < position; i++) {
            System.out.print(MARKER_POSITION);
        }
    }

    public static void printWinners(List<String> winnerNames) {
        String winners = String.join(DELIMITER_WINNERS, winnerNames);
        System.out.println(PREFIX_WINNERS + winners);
    }
}