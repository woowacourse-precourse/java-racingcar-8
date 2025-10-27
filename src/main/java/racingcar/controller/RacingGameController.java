package racingcar.controller;

import java.util.List;
import racingcar.domain.NameParser;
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

    public void run() {
        String nameInput = getValidateNames();
        if(nameInput == null) return;

        racingGameService.createCars(nameInput);

        int count = getValidateCount();
        if(count == -1) return;

        RacingGame racingGame = racingGameService.createGame(nameInput, count);
        playGame(racingGame, count);
        printWinners(racingGame);
    }

    private String getValidateNames() {
        String nameInput = inputView.getNames();
        try {
            NameParser.parseNames(nameInput);
            return nameInput;
        } catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
            return null;
        }
    }

    private int getValidateCount() {
        try {
            return Integer.parseInt(inputView.getCount());
        } catch (NumberFormatException e) {
            System.out.println("시도 횟수는 숫자만 입력해야 합니다.");
            return -1;
        }
    }

    private void playGame(RacingGame racingGame, int count) {
        outputView.printMessage();
        for (int i = 0; i < count; i++) {
            racingGame.playRound();
            outputView.printRoundResult(racingGame.getCars());
        }
    }

    private void printWinners(RacingGame racingGame) {
        List<String> winners = racingGameService.getWinners(racingGame);
        outputView.printWinners(winners);
    }
}
