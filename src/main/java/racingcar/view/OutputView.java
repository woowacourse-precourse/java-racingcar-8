package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public final class OutputView {
    private OutputView() {}

    public static void printResultHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRound(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.name() + " : " + "-".repeat(car.position()));
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
