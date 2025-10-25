package racingcar.presentation.controller;


import racingcar.application.service.game.GameService;
import racingcar.domain.car.CarSnapshot;
import racingcar.domain.game.Game;
import racingcar.presentation.controller.util.ParseUtil;
import racingcar.presentation.controller.validation.InputValidator;
import racingcar.presentation.view.InputView;
import racingcar.presentation.view.OutputView;

import java.util.Arrays;
import java.util.List;

public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    public void runGame() {
        // input view
        String carNames = InputView.getCarNames();
        String attemptCountStr = InputView.getAttemptCount();

        // data processing
        List<String> carNameList = Arrays.stream(carNames.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .peek(InputValidator::carNameValidate)
                .toList();
        int attemptCount = ParseUtil.parseInt(attemptCountStr);

        // call service
        Game game = gameService.gameStart(carNameList, attemptCount);

        // output view
        OutputView.printHistoryHeader();

        for (List<CarSnapshot> carSnapshots : game.getHistory()) {
            carSnapshots.forEach(carSnapshot -> {
                OutputView.printHistory(carSnapshot.getName(), carSnapshot.progress());
            });
            OutputView.printLineBreak();
        }

        String winnerNames = String.join(", ", game.winnerNameList());

        OutputView.printWinner(winnerNames);
    }
}
