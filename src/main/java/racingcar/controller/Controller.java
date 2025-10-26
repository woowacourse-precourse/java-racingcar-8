package racingcar.controller;


import static java.util.stream.IntStream.range;

import java.util.List;
import racingcar.domain.Cars;
import racingcar.view.InputView;

public class Controller {
    public void run(){
        String input = InputView.requestCarNames();
        Cars cars = Cars.create(input);

        String roundCount = InputView.requestRoundCount();


    }


    private void startRounds(Cars cars, int roundCount) {
        range(0, roundCount)
                .mapToObj(round -> cars)
                .forEach(Controller::playRound);
    }


    private static void playRound(Cars cars){


    }
}
