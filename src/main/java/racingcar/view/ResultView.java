package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

public class ResultView {
    public static void printStart() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRound(Cars cars) {
        for (Car c : cars.getValues()) {
            System.out.println(c.getName() + " : " + "-".repeat(c.getPosition()));
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
