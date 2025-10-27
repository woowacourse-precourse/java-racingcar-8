package racingcar;

import java.util.List;

public class OutputPrinter {

    public static void printStart() {
        System.out.println("실행 결과");
    }

    public static void printRaceProgress(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
