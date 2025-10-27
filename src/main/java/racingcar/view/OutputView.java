package racingcar.view;

import racingcar.model.Car;
import java.util.List;

public class OutputView {
    public static void printRoundHeader() {
        System.out.println("\n실행 결과");
    }

    public static void printRound(List<Car> carsSnapshot) {
        for (Car c : carsSnapshot) {
            System.out.println(c.getName() + " : " + c.getPositionBar());
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
