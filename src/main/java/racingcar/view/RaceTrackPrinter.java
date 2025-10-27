package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class RaceTrackPrinter {
    private static final String RESULT_HEADER = "실행 결과";
    private static final String WINNER_MESSAGE = "최종 우승자 : ";

    public static void printResultHeader() {
        System.out.println(RESULT_HEADER);
    }

    public static void printRoundProgress(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println(WINNER_MESSAGE + String.join(", ", winners));
    }
}
