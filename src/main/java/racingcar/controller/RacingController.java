package racingcar.controller;

import racingcar.domain.Car;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;
    private final RacingService racingService;

    public RacingController(InputView inputView, OutputView outputView, RacingService racingService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.racingService = racingService;
    }

    public void run() {
        List<Car> cars = racingService.prepareCars(inputView.readCarNames());
        int tryCount = racingService.parseTryCount(inputView.readTryCount());

        outputView.printHeader();
        for (int i = 0; i < tryCount; i++) {
            racingService.moveAll(cars);
            outputView.printRound(cars);
        }
        outputView.printWinners(racingService.findWinners(cars));
    }
}