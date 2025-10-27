package racingcar.controller;

import java.util.List;
import racingcar.model.Cars;
import racingcar.view.Input;
import racingcar.view.Output;
import racingcar.util.Parser;

public class RaceController {
    public RaceController() {
    }

    public void run() {
        String rawInputName = Input.readCarNames();
        List<String> names = Parser.parseInput(rawInputName);

        String rawInputTryNum = Input.readTryNums();
        int tryNumber = Parser.parseTryNumber(rawInputTryNum);

        Cars cars = Cars.formNames(names);

        Output.printExecutionResultMessage();
        for (int i = 0; i < tryNumber; i++) {
            cars.runRound();
            Output.printRoundResult(cars.getCarStatuses());
        }

        List<String> winners = cars.findWinnerNames();
        Output.printWinners(winners);
    }
}
