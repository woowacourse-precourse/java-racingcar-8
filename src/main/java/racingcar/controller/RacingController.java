package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.Register;
import racingcar.model.Driver;
import racingcar.model.WinnerJudge;
import racingcar.util.Parser;
import racingcar.view.Input;
import racingcar.view.Output;

public class RacingController {

    private final Input input;
    private final Output output;
    private final Parser parser;

    public RacingController(Input input, Output output, Parser parser) {
        this.input = input;
        this.output = output;
        this.parser = parser;
    }

    public void start() {
        List<String> carNames = parser.parseCarNames(input.readCarNames());
        Register register = new Register(carNames);
        List<Car> cars = register.createCars();

        race(cars);
    }

    private void race(List<Car> cars) {
        int count = parser.parseCount(input.readCount());

        List<Driver> drivers = getDrivers(cars);

        output.printResult();
        for (int i = 0; i < count; i++) {
            drivers.forEach(Driver::controlCar);
            output.printRacingResult(cars);
        }

        finish(cars);
    }

    private void finish(List<Car> cars) {
        WinnerJudge winnerJudge = new WinnerJudge(cars);
        List<String> winners = winnerJudge.findWinners();
        output.printFinalWinners(winners);
    }

    private static List<Driver> getDrivers(List<Car> cars) {
        return cars.stream()
                .map(Driver::new)
                .toList();
    }
}
