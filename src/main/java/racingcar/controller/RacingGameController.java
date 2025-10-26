package racingcar.controller;

import java.util.List;
import racingcar.domain.RacingGame;
import racingcar.service.RacingGameService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RacingGameService racingGameService;

    public RacingGameController(InputView inputView, OutputView outputView, RacingGameService racingGameService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.racingGameService = racingGameService;
    }

    public String startGame(String nameInput, int roundCount) {
        RacingGame racingGame = racingGameService.createGame(nameInput, roundCount);
        racingGameService.playGame(racingGame);
        List<String> winners = racingGameService.getWinners(racingGame);
        return String.join(",", winners);
    }

    public void run() {
        String nameInput = inputView.getNames();
        int count = Integer.parseInt(inputView.getCount());
        outputView.printMessage();
        RacingGame racingGame = racingGameService.createGame(nameInput, count);

        for (int i = 0; i < count; i++) {
            racingGame.playRound();
            outputView.printRoundResult(racingGame.getCars());
        }

        List<String> winners = racingGameService.getWinners(racingGame);
        outputView.printWinners(winners);
    }
}
