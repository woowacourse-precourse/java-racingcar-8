package racingcar.view;

import java.util.List;
import racingcar.car.Car;

public class OutputView {

    private static final String WINNER_MESSAGE_PREFIX = "최종 우승자 : ";
    private static final String OUTPUT_SEPARATOR = ", ";
    public static final String RACING_RESULT_HEADER = "실행 결과";

    public static void printWinningCars(List<String> cars) {
        System.out.println(WINNER_MESSAGE_PREFIX + String.join(OUTPUT_SEPARATOR, cars));
    }

    public static void printRacingStartMessage() {
        System.out.println(RACING_RESULT_HEADER);
    }

    public static void printCurrentCarPosition(List<Car> cars) {
        StringBuilder result = new StringBuilder();
        for (Car car : cars) {
            String name = car.getName();
            int position = car.getPosition();
            result.append(name).append(" : ").append("-".repeat(position)).append("\n");
        }

        System.out.println(result.toString());
    }

}
