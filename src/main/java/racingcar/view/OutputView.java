package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {
    public static void printResultTitle() {
        System.out.println("실행 결과");
    }

    public static void printRoundResult(List<Car> cars) {
        cars.forEach(car -> System.out.println(car.getName() + " : " + "-".repeat(car.getLocation())));
        System.out.println();
    }

    public static void printResult(List<String> winners) {
        String result = String.join(", ", winners);
        System.out.println("최종 우승자 : " + result);
    }
}
