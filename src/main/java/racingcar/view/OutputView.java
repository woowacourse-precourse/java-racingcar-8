package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {
    public static void printResultTitle() {
        System.out.println();
        System.out.println(ViewMessages.RESULT_TITLE);
    }

    public static void printRoundResult(List<Car> cars) {
        cars.forEach(car -> {
            String name = car.getName();
            String position = ViewMessages.POSITION_SYMBOL.repeat(car.getLocation());

            System.out.println(name + ViewMessages.NAME_POSITION_DELIMITER + position);
        });
        System.out.println();
    }

    public static void printResult(List<String> winners) {
        String result = String.join(ViewMessages.COMMA, winners);
        System.out.println(ViewMessages.WINNER_PREFIX + result);
    }
}
