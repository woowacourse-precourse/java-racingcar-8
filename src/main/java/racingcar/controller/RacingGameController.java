package racingcar.controller;

import racingcar.service.RacingGameService;
import racingcar.view.InputView;

public class RacingGameController {
    private final InputView inputView;
    private final RacingGameService racingGameService;

    public RacingGameController(InputView inputView, RacingGameService racingGameService) {
        this.inputView = inputView;
        this.racingGameService = racingGameService;
    }

    public void run() {
        String nameInput = inputView.getNames();
        int count = Integer.parseInt(inputView.getCount());

        racingGameService.createGame(nameInput, count);
    }
}
