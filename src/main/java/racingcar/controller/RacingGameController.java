package racingcar.controller;

import java.util.List;
import racingcar.model.AttemptCount;
import racingcar.model.Cars;
import racingcar.policy.MovePolicy;
import racingcar.policy.NumberGenerator;
import racingcar.policy.RandomNumberGenerator;
import racingcar.policy.ThresholdMovePolicy;
import racingcar.support.NameParser;
import racingcar.view.InputView;
import racingcar.view.ResultView;

public class RacingGameController {
    public void run() {
        String rawNames = InputView.readNames();
        List<String> names = NameParser.parse(rawNames);

        String rawAttempt = InputView.readAttempt();
        AttemptCount attempts = AttemptCount.from(rawAttempt);

        Cars cars = Cars.of(names);
        NumberGenerator generator = new RandomNumberGenerator();
        MovePolicy policy = new ThresholdMovePolicy(4);

        ResultView.printHeader();
        for(int i = 0; i <attempts.value(); i++){
            cars.moveAll(generator,policy);
            ResultView.printRound(cars);
        }
        ResultView.printWinners(cars.winnerNames());
    }
}
