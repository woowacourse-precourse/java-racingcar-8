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
    }
}
