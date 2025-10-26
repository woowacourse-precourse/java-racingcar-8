package racingcar.controller;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.Drive;
import racingcar.util.CarDriverNameValidator;
import racingcar.util.TryCountValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;

    public RacingController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        Cars cars = setupCars();
        int tryCount = setupTryCount();
        runRace(cars, tryCount);
        showWinners(cars);
    }

    private Cars setupCars() {
        String namesInput = inputView.readCarNames();
        String[] validatedNames = CarDriverNameValidator.validateCarNames(namesInput); //

        List<Car> carList = Arrays.stream(validatedNames)
                .map(String::trim)
                .map(Car::of)
                .collect(Collectors.toList());

        return Cars.of(carList);
    }

    private int setupTryCount() {
        String tryInput = inputView.readTryCount();
        return TryCountValidator.validateTryCount(tryInput); //
    }

    private void runRace(Cars cars, int tryCount) {
        outputView.printExecutionResultHeader();

        for (int i = 0; i < tryCount; i++) {
            cars.moveAll(new Drive());
            outputView.printRoundResult(cars.getCars());
        }
    }

    private void showWinners(Cars cars) {
        List<String> winnerNames = cars.findWinnerNames();
        outputView.printWinners(winnerNames);
    }
}
