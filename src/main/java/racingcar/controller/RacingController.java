package racingcar.controller;

import java.util.ArrayList;
import java.util.List;
import racingcar.entity.Car;
import racingcar.view.InputView;

public class RacingController {
    private final InputView inputView;

    public RacingController(InputView inputView) {
        this.inputView = inputView;
    }

    public void run() {
        List<Car> cars = inputView.inputCarNames().stream()
                .map(Car::new)
                .toList();
        int tryCount = inputView.inputTryCount();
    }


}
