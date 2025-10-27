package racingcar.controller;

import racingcar.domain.AttemptCount;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void start(){
        List<String> carNames = inputView.readCarNames();
        int attemptCountInput = inputView.readAttemptCount();

        AttemptCount attemptCount = new AttemptCount(attemptCountInput);

        List<Car> carList = carNames.stream()
                .map(Car::new)
                .toList();

        Cars cars = new Cars(carList);

        outputView.printStartMessage();
        for (int i = 0; i < attemptCount.getValue(); i++) {
            cars.moveAll();
            outputView.printRoundResult(cars);
        }
        outputView.printWinners(cars.getWinners());
    }
}
