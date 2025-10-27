package racingcar.controller;

import racingcar.model.Cars;
import racingcar.model.RacingGame;
import racingcar.utils.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import java.util.List;

public class RacingGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RandomNumberGenerator randomNumberGenerator;
    
    public RacingGameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.randomNumberGenerator = new RandomNumberGenerator();
    }
    
    public void run() {
        List<String> carNames = inputView.readCarNames();
        int racingCount = inputView.readRacingCount();
        
        Cars cars = Cars.from(carNames);
        RacingGame racingGame = new RacingGame(cars, randomNumberGenerator);
        
        playGame(racingGame, racingCount);
        announceWinners(racingGame);
    }
    
    private void playGame(RacingGame racingGame, int racingCount) {
        outputView.printRaceStart();
        
        for (int count = 0; count < racingCount; count++) {
            racingGame.playRound();
            outputView.printRoundResult(racingGame.getCars());
        }
    }
    
    private void announceWinners(RacingGame racingGame) {
        List<String> winners = racingGame.getWinners();
        outputView.printWinners(winners);
    }
}