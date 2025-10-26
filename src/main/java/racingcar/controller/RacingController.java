package racingcar.controller;

import java.util.ArrayList;
import java.util.List;
import racingcar.entity.Car;
import racingcar.entity.Cars;
import racingcar.entity.Position;
import racingcar.view.InputView;

public class RacingController {
    private final InputView inputView;

    public RacingController(InputView inputView) {
        this.inputView = inputView;
    }

    public void run() {
        Cars cars = new Cars(readCarNames());
        int tryCount = inputView.inputTryCount();
    }

    private List<Car> readCarNames() {
        return inputView.inputCarNames().stream()
                .map(h -> new Car(h, Position.ZERO))
                .toList();
    }


}
