package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;
import java.util.StringJoiner;

public final class OutputView {  // ← final 추가

    private OutputView() { }

    public static void printRunHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRound(Cars cars) {
        for (Car car : cars.asList()) {
            System.out.println(car.name() + " : " + "-".repeat(car.position()));
        }
        System.out.println();
    }

    public static void printWinners(List<String> names) {
        StringJoiner joiner = new StringJoiner(", ");
        for (String name : names) {
            joiner.add(name);
        }
        System.out.println("최종 우승자 : " + joiner.toString());
    }
}
