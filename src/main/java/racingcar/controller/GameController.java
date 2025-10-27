package racingcar.controller;

import racingcar.domain.car.Cars;
import racingcar.domain.game.RacingGame;
import racingcar.domain.input.Input;
import racingcar.domain.input.TryCount;
import racingcar.domain.move.MovePolicy;
import racingcar.domain.name.NameParser;
import racingcar.domain.name.Names;
import racingcar.ui.InputView;
import racingcar.ui.OutputView;

public class GameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final MovePolicy movePolicy;

    public GameController(InputView inputView, OutputView outputView, MovePolicy movePolicy) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.movePolicy = movePolicy;
    }

    public void run() {
        Input input = inputView.readCarNames();
        TryCount tryCount = inputView.readTryCount();

        Names names = NameParser.parse(input);
        Cars cars = Cars.from(names);

        RacingGame game = new RacingGame(cars, movePolicy);
        
        for (int i = 0; i < tryCount.getValue(); i++) {
            game.playRound();
            outputView.printRaceResult(game.getCars());
        }
        
        outputView.printWinners(game.getCars());
    }
}
