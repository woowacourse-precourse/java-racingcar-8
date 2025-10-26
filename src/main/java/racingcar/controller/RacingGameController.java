package racingcar.controller;

import racingcar.domain.Car;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RacingGameController {
    public static void run() {
        List<Car> cars = readCars();
        int tryCount = InputView.readTryCount();
    }

    private static List<Car> readCars() {
        List<String> names = InputView.readCarNames();
        Set<String> seen =  new HashSet<String>();
        List<Car> cars = new ArrayList<>();

        for (String name : names) {
            if (!seen.add(name)) {
                throw new IllegalStateException("자동차 이름이 중복됩니다: " + name);
            }
            cars.add(new Car(name));
        }

        return cars;
    }
}
