package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.CarFactory;
import racingcar.view.InputView;

import java.util.List;

public class RacingController {

    private final InputView inputView;
    private final CarFactory carFactory;

    public RacingController() {
        this.inputView = new InputView();
        this.carFactory = new CarFactory();
    }

    public void run() {
        List<String> names = inputView.getNames();
        Integer numberOfMoves = inputView.getMoveNum();
        List<Car> cars = carFactory.createCars(names);
    }
}
