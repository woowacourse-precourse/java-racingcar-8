package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

public class OutputView {

    private OutputView() { }

    public static void printRunHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRound(Cars cars) {
        for (Car car : cars.asList()) {
            System.out.println(car.name() + " : " + "-".repeat(car.position()));
        }
        System.out.println(); // 라운드 간 공백 라인
    }
}
