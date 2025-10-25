package racingcar.controller;

import java.util.ArrayList;
import java.util.List;
import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.service.CarService;
import racingcar.validator.InputValidator;
import racingcar.view.Input;
import racingcar.view.Output;


public class RacingGame {
    private final CarService carService;

    public RacingGame(CarService carService) {
        this.carService = carService;
    }

    public void run() {
        try {
            String carNames = InputValidator.of(Input.getCarNames()).checkEmpty().getValue();
            int gameCount = InputValidator.of(Input.getPlays()).checkEmpty().checkNumeric().asInt();

            Cars cars = carService.createCars(carNames);
            List<List<Car>> result = cars.gamePlay(gameCount);

            Output.printResult(result, cars.getWinners());
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            throw e;
        }
    }
}
