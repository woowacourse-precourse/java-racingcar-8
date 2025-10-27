package racingcar.controller;

import racingcar.domain.Race;
import racingcar.domain.RandomMoveStrategy;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGame {
    public void run() {
        OutputView.printAskNames();
        var carNames = InputView.readNames();

        OutputView.printAskAttempts();
        int attemptCount = InputView.readAttempts();

        var race = Race.of(carNames, attemptCount, new RandomMoveStrategy());
        OutputView.printResultTitle();

        while (race.hasNextRound()) {
            race.playOneRound();
            OutputView.printRound(race.snapshot());
        }

        OutputView.printWinners(race.winners());
    }
}