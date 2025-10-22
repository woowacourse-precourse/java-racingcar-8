package racingcar.controller;

import java.util.List;
import racingcar.dto.CarNames;
import racingcar.dto.Cars;
import racingcar.dto.Winners;
import racingcar.model.Car;
import racingcar.service.RacingGameService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final RacingGameService racingGameService;

    public RacingGameController(InputView inputView, OutputView outputView,
                                RacingGameService racingGameService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.racingGameService = racingGameService;
    }

    public void run() {
        try {
            Cars cars = createCars();
            int attempt = readAttempt();

            executeRounds(cars, attempt);
            Winners winners = getWinner(cars);

            outputView.printResult(winners);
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
            outputView.printRoundResult(cars);
        }
    }

    private Winners getWinner(Cars cars) {
        int maxPosition = findMaxPosition(cars);

        List<String> winners = cars.getCars().stream()
                                   .filter(car -> car.getPosition() == maxPosition)
                                   .map(Car::getName)
                                   .toList();

        return new Winners(winners);
    }

    private int findMaxPosition(Cars cars) {
        return cars.getCars().stream()
                   .mapToInt(Car::getPosition)
                   .max()
                   .orElse(0);
    }
}
