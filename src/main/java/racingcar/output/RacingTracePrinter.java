package racingcar.output;

import racingcar.domain.Car;
import racingcar.domain.Cars;

public class RacingTracePrinter {

    public void printHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void print(Cars cars) {

        for (Car car : cars.getValue()) {

            System.out.println(car.toString());
        }
        System.out.println();
    }
}
