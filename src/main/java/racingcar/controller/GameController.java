package racingcar.controller;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Car;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class GameController {
    private List<Car> cars;
    private int trialCount;

    public void start() {
        try {
            List<String> carNames = InputView.readCarNames();
            cars = createCars(carNames);
            trialCount = InputView.readTrialCount();

            OutputView.printStartMessage();

            // TODO 경주 진행 및 결과 출력 로직
        } catch (IllegalArgumentException e) {
            OutputView.printErrorMessage(e.getMessage());
        }
    }

    private List<Car> createCars(List<String> carNames) {
        return carNames.stream()
            .map(Car::new)
            .collect(Collectors.toList());
    }

}
