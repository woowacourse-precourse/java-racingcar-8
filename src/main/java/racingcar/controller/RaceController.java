package racingcar.controller;

import java.util.List;
import java.util.Arrays;
import racingcar.model.Cars;
import racingcar.view.Input;
import racingcar.view.Output;
import racingcar.util.Parser;
import racingcar.util.NumberGenerator;
import racingcar.model.Car;

public class RaceController {
    public RaceController() {

    }

    public void run() {
        String rawInputName = Input.readCarNames();
        List<String> names = Parser.parseInput(rawInputName);

        String rawInputTryNum = Input.readTryNums();
        int tryNumber = Integer.parseInt(rawInputTryNum);

        Cars cars = Cars.formNames(names);

        Output.printExecutionResultMessage();
        for (int i = 0; i < tryNumber; i++) {
            cars.runRound(NumberGenerator.getRandomNumber());
            Output.printRoundResult(cars.getCarStatuses());
        }

        List<String> winners = cars.findWinnerNames();
        Output.printWinners(winners);
    }
}
