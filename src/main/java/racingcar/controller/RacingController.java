package racingcar.controller;

import java.util.List;
import racingcar.repository.CarRepository;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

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
        List<String> carNames = inputView.inputCarNames();
        int tryNumber = inputView.inputTryNumber();
        racingService.saveCars(carNames);
        raceStart(tryNumber);
        outputView.printFinalWinner(racingService.findWinners());
    }

    private void raceStart(int tryNumber) {
        for(int i = 0; i < tryNumber; i++) {
            racingService.raceRound();
            outputView.printRound(racingService.findCars());
        }
    }

}
