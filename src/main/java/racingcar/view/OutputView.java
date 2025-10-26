package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {

    private static boolean isFirstRound = true;

    public static void printRoundResults(List<Car> cars) {
        if (isFirstRound) {
            System.out.println("\n실행 결과");
            isFirstRound = false;
        }
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
