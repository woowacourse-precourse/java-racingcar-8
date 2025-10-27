package racingcar.controller;

import racingcar.dto.CarStatus;
import racingcar.model.Cars;
import racingcar.model.MoveStrategy;
import racingcar.model.RandomNumberMoveStrategy;
import racingcar.model.Rounds;
import racingcar.service.CarRacingService;
import racingcar.util.Splitter;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class CarRacingGameController {
    private final InputView inputView;
    private final OutputView outputView;

    public CarRacingGameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        CarRacingService game = gameInit();
        outputView.printStart();

        playUntilFinish(game);

        outputView.printWinners(game.winners());
    }

    private CarRacingService gameInit() {
        Cars cars = initCars();
        Rounds rounds = initRounds();
        MoveStrategy strategy = new RandomNumberMoveStrategy();
        return new CarRacingService(cars, rounds, strategy);
    }

    private Cars initCars() {
        String carNames = inputView.readCarNames();
        List<String> splitNames = Splitter.split(carNames);
        return Cars.from(splitNames);
    }

    private Rounds initRounds() {
        String numberOfRounds = inputView.readNumberOfRounds();
        return Rounds.of(numberOfRounds);
    }

    private void playUntilFinish(final CarRacingService game) {
        while (game.canContinue()) {
            List<CarStatus> carStatuses = game.playRound();
            outputView.printRound(carStatuses);
        }
    }

}
