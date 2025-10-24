package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        List<Car> cars = createCars();
    }

    private List<Car> createCars() {
        List<String> parsedCarNames = Parser.parseCarNames(readCarNames());
        Validator.validateCarNameLength(parsedCarNames);
        return createCarList(parsedCarNames);
    }

    private String readCarNames() {
        outputView.printCarNamePrompt();
        return inputView.readCarNameString();
    }

    private List<Car> createCarList(List<String> parsedCarNames) {
        List<Car> cars = new ArrayList<>();
        for (String carName : parsedCarNames) {
            cars.add(new Car(carName));
        }
        return cars;
    }
}
