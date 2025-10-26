package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class OutputView {
    private static final String FIRST_PLAY_MESSAGE = "\n실행 결과";

    public static void printFirst() {
        System.out.println(FIRST_PLAY_MESSAGE);
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : ");
            for (int i = 0; i < car.getMoves(); i++) {
                System.out.print('-');
            }
            System.out.println();
        }
        System.out.println();
    }
}
