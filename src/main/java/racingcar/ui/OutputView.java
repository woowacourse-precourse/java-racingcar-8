package racingcar.ui;

import racingcar.domain.Car;

import java.util.List;

public final class OutputView {
    public static void printHeader() {
        System.out.println("실행 결과");
    }

    public static void printRound(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.toString()); // "이름: ---"
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
