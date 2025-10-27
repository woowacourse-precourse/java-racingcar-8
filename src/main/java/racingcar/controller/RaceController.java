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
        int tryNumber = parseTryNumber(rawInputTryNum);

        Cars cars = Cars.formNames(names);

        Output.printExecutionResultMessage();
        for (int i = 0; i < tryNumber; i++) {
            cars.runRound();
            Output.printRoundResult(cars.getCarStatuses());
        }

        List<String> winners = cars.findWinnerNames();
        Output.printWinners(winners);
    }

    private int parseTryNumber(String tryNum) {
        int tryNumber;
        try {
            tryNumber = Integer.parseInt(tryNum);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자 입력만 가능합니다.");
        }
        if (tryNumber <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 양수 입력만 가능합니다.");
        }
        return tryNumber;
    }
}
