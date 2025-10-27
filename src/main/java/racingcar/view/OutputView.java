package racingcar.view;

import racingcar.model.Car;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    private static final String FIRST_PLAY_MESSAGE = "\n실행 결과";
    private static final String FINAL_WINNERS_MESSAGE = "최종 우승자 : ";

    public static void printFirst() {
        System.out.println(FIRST_PLAY_MESSAGE);
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.print(car.getName() + " : ");
            for (int i = 0; i < car.getMoves(); i++) {
                System.out.print('-');
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void printFinalResult(List<Car> winners) {
        String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));

        System.out.println(FINAL_WINNERS_MESSAGE + winnerNames);
    }
}
