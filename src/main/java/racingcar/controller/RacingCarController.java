package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.service.RacingCarService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingCarController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RacingCarService racingCarService;

    public RacingCarController(InputView inputView, OutputView outputView, RacingCarService racingCarService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.racingCarService = racingCarService;
    }

    public void run() {
        outputView.outputCarNames();
        String carNames = inputView.inputCarNames();
        List<Car> cars = racingCarService.parseCarNames(carNames);

        outputView.outputNumber();
        int number = inputView.inputAttemptCount();
        racingCarService.validateAttemptCount(number);

        outputView.outputExecutionResult();
        List<List<Car>> raceResults = racingCarService.race(number, cars);
        outputView.printRounds(raceResults);

        List<Car> winners = racingCarService.findWinners(cars);
        outputView.printWinners(winners);
    }
}
