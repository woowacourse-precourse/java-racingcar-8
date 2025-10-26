package racingcar.controller;

import racingcar.exception.ApplicationException;
import racingcar.exception.InputException;
import racingcar.model.Cars;
import racingcar.model.Round;
import racingcar.model.strategy.NumberGenerator;
import racingcar.view.Input;
import racingcar.view.Output;

import java.util.Arrays;
import java.util.List;

public class RacingController {

    private static final String CAR_NAMES_INPUT_PATTERN = "^[^,]+(,[^,]+)*$";
    private static final String CAR_NAMES_DELIMITER = ",";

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
        return parseRoundNumberToInteger(roundNumber);
    }

    private static int parseRoundNumberToInteger(String roundNumber) {
        try {
            return Integer.parseInt(roundNumber.trim());
        } catch (NumberFormatException e) {
            throw new ApplicationException(InputException.INVALID_ROUND_NUMBER_FORMAT);
        }
    }

    private List<String> getCarNames() {
        Output.printCarNamesInputMessage();
        String carNames = Input.read();
        validateCarNamesPattern(carNames);
        return Arrays.stream(carNames.split(CAR_NAMES_DELIMITER))
                .map(String::trim)
                .toList();
    }

    private static void validateCarNamesPattern(String carNames) {
        if (!carNames.matches(CAR_NAMES_INPUT_PATTERN)) {
            throw new ApplicationException(InputException.INVALID_CAR_NAMES_FORMAT);
        }
    }
}
