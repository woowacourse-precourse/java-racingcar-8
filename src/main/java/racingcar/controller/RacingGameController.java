package racingcar.controller;

import racingcar.domain.car.CarName;
import racingcar.domain.car.parser.Parser;
import racingcar.domain.race.AttemptCount;
import racingcar.domain.race.Race;
import racingcar.domain.race.judge.WinnerJudge;
import racingcar.domain.race.strategy.MoveStrategy;
import racingcar.provider.NumberProvider;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final WinnerJudge winnerJudge;
    private final NumberProvider numberProvider;
    private final MoveStrategy<Integer> moveStrategy;
    private final Parser<CarName> parser;


    public RacingGameController(WinnerJudge winnerJudge, NumberProvider numberProvider, MoveStrategy<Integer> moveStrategy, Parser<CarName> parser) {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.winnerJudge = winnerJudge;
        this.numberProvider = numberProvider;
        this.moveStrategy = moveStrategy;
        this.parser = parser;
    }

    public void run() {
        Race race = initializeRace();
        race = playRounds(race, getAttemptCount());
        printWinners(race);
    }

    private Race initializeRace() {
        String carNamesInput = inputView.readCarNames();
        List<CarName> carNames = parser.parse(carNamesInput);
        return Race.create(carNames, winnerJudge, numberProvider, moveStrategy);
    }

    private AttemptCount getAttemptCount() {
        return AttemptCount.create(inputView.readAttemptCount());
    }

    private Race playRounds(Race race, AttemptCount attemptCount) {
        Race currentRace = race;
        for (int i = 0; i < attemptCount.getValue(); i++) {
            currentRace = currentRace.playRound();
            outputView.printRoundResult(currentRace.toRoundResult());
        }
        return currentRace;
    }

    private void printWinners(Race race) {
        outputView.printWinners(race.findWinners());
    }
}

