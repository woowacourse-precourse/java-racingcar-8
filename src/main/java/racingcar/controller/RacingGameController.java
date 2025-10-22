package racingcar.controller;

import java.util.List;
import racingcar.dto.CarNames;
import racingcar.dto.Cars;
import racingcar.model.Car;
import racingcar.service.RacingGameService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final RacingGameService racingGameService;

    public RacingGameController(InputView inputView, OutputView outputView, RacingGameService racingGameService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.racingGameService = racingGameService;
    }

    public void run() {
        try {
            Cars cars = createCars();
            int attempt = readAttempt();

            executeRounds(cars, attempt);

            outputView.printResult();
        } catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
            throw e;
        }
    }

    private Cars createCars() {
        CarNames carNames = inputView.readCarNames();
        return convertToCars(carNames);
    }

    private Cars convertToCars(CarNames carNames) {
        List<Car> cars = carNames.getCarNames().stream()
                                 .map(Car::new)
                                 .toList();
        return new Cars(cars);
    }

    private int readAttempt() {
        return inputView.readNumberOfAttempt();
    }

    private void executeRounds(Cars cars, int attempt) {
        for (int i = 0; i < attempt; i++) {
            racingGameService.executeRound(cars);
            outputView.printRoundResult();
        }
    }
}
