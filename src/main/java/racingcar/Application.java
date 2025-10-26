package racingcar;
import racingcar.controller.RacingGameController;
import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {

    List<Car> cars = RacingGameController.getCars();
    for (Car car : cars) {
        System.out.println(car.getName());
    }
    }
}
