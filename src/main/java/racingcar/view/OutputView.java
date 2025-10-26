package racingcar.view;

import racingcar.domain.Car;

import java.util.List;
import java.util.stream.Collectors;

public final class OutputView {
    private OutputView() {}

    public static void printStart() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRound(List<Car> cars) {
        cars.forEach(System.out::println);
        System.out.println();
    }

    public static void printWinners(List<Car> winners) {
        String names = winners.stream().map(Car::getName).collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + names);
    }
}
