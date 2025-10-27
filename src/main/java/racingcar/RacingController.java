package racingcar;

import java.util.List;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        List<Car> cars = inputView.readCars();
        int tryCount = inputView.readTryCount();
        RacingService racingService = new RacingService(cars);

        for (int i = 0; i < tryCount; i++) {
            racingService.moveCars();
            outputView.printRound(cars);
        }

        List<String> winners = racingService.findWinners();
        outputView.printWinners(winners);
    }
}
