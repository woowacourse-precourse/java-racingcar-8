package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(final InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void startRacing() {
        final String carNames = inputView.inputCarNames();
        final Cars cars = new Cars(carNames);

        final long racingFrequency = inputView.inputRacingFrequency();

        outputView.outputRacingResultMessage();
        raceRound(cars, racingFrequency);

        List<Car> winners = cars.judgeWinners();
        outputView.outputWinners(winners);
    }

    private void raceRound(final Cars cars, final long racingFrequency) {
        for (int i = 0; i < racingFrequency; i++){
            cars.move();
            outputView.outputRaceRoundResult(cars);
        }
    }
}
