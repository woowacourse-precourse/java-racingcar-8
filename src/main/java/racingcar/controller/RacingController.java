package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.RacingService;
import racingcar.parser.CarNameParser;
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
        String carNames = inputView.readCarNames();
        Integer attempts = inputView.readAttempts();
        List<String> carNameList = CarNameParser.parse(carNames);

        racingService.initCarList(carNameList);
        List<Car> carList = racingService.getCarList();

        outputView.showRacingResultTitle();
        for (int i = 0; i < attempts; i++) {
            racingService.race();
            outputView.showRacingResult(carList);
        }

        Integer maxForwardCount = racingService.findMaxForwardCount();
        List<String> winnerList = racingService.findWinners(maxForwardCount);

        outputView.showRacingWinner(winnerList);
        inputView.close();
    }
}
