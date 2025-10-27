package racingcar.model.controller;

import racingcar.model.dto.RaceResult;
import racingcar.service.RaceService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RaceController {

    private final InputView inputView;
    private final OutputView outputView;
    private final RaceService raceService;

    public RaceController(final InputView inputView, final OutputView outputView, final RaceService raceService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.raceService = raceService;
    }

    public void run() {
        String rawPlayerNames = inputView.readPlayerNames();
        int attempts = inputView.readAttempts();

        RaceResult result = raceService.race(rawPlayerNames, attempts);

        outputView.printResult(result);
    }
}
