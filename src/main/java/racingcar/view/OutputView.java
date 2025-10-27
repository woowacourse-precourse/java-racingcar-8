package racingcar.view;

import racingcar.domain.Cars;
import java.util.List;

public class OutputView {
    public static void printHeader() {
        System.out.println("\n실행 결과");
    }

    public static void printRound(Cars cars) {
        cars.all().forEach(car ->
                System.out.println(car.name() + " : " + "-".repeat(car.position()))
        );
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}