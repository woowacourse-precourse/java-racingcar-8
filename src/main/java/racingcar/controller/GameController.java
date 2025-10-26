package racingcar.controller;

import java.util.List;
import racingcar.model.InputValidator;
import racingcar.model.domain.RacingCar;
import racingcar.model.service.GameService;
import racingcar.view.GameView;

public class GameController {
    private GameView view;
    private GameService service;
    private InputValidator validator = new InputValidator();

    public GameController(GameView view, GameService service) {
        this.view = view;
        this.service = service;
    }

    public void run() {
        String carNames = view.getCarNames();
        List<String> validateCarNames = validator.parseAndValidateCarNames(carNames);
        List<RacingCar> racingCars = service.initializeCars(validateCarNames);

        String attemptCount = view.getAttemptCount();
        int attempt = validator.validateAttemptCount(attemptCount);

        view.displayGameStart();
        for (int i = 0; i < attempt; i++) {
            service.playRound(racingCars);
            view.displayRoundResult(racingCars);
        }

        List<RacingCar> winner = service.getWinner(racingCars);
        view.displayWinner(winner);
    }
}
