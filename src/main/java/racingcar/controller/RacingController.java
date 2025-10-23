package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.Racing;
import racingcar.validator.CarNameValidator;
import racingcar.validator.RoundCountValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String name = inputView.getCarNames();
        String count = inputView.getRoundCount();

        RoundCountValidator.validatePositiveInteger(count);
        Racing racing = Racing.fromInput(name, count);
        CarNameValidator.validateLength(racing.getCars());
        CarNameValidator.validateBlank(racing.getCars());

        outputView.printResultMessage();
        for (int i = 0; i < racing.getRoundCount(); i++) {
            racing = racing.playRound();
            List<Car> cars = racing.getCars();
            printCars(cars);
        }

        printWinners(racing.getWinners());
    }

    private void printCars(List<Car> cars) {
        for (Car car : cars) {
            outputView.printCarState(car.getName(), car.getMoveCount());
        }
        outputView.printBlankLine();
    }

    private void printWinners(List<Car> winners) {
        List<String> winnersNames = winners.stream()
                .map(Car::getName)
                .toList();
        outputView.printWinners(winnersNames);
    }
}
