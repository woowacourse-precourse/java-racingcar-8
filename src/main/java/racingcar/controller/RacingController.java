package racingcar.controller;

import racingcar.model.Cars;
import racingcar.model.Round;
import racingcar.model.strategy.NumberGenerator;
import racingcar.parser.InputParser;
import racingcar.view.Input;
import racingcar.view.Output;

import java.util.List;

public class RacingController {

    private final NumberGenerator numberGenerator;

    public RacingController(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public void run() {
        List<String> carNames = getCarNames();
        Cars cars = Cars.of(carNames, numberGenerator);
        int roundNumber = getRoundNumber();
        Round round = Round.from(roundNumber);

        startRacing(round, cars);

        Output.printWinners(cars.getWinners());
    }

    private static void startRacing(Round round, Cars cars) {
        Output.printRacingStartMessage();
        for (int i = 0; i < round.getRound(); i++) {
            cars.runRound();
            Output.printRoundResult(cars);
        }
    }

    private static int getRoundNumber() {
        Output.printRoundsInputMessage();
        String roundNumber = Input.read();
        return InputParser.parseRoundNumberToInteger(roundNumber);
    }

    private List<String> getCarNames() {
        Output.printCarNamesInputMessage();
        String carNames = Input.read();
        return InputParser.parseCarNamesToList(carNames);
    }
}
