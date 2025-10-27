package racingcar.controller;


import static java.util.stream.IntStream.range;

import java.util.List;
import racingcar.domain.Cars;
import racingcar.dto.RoundResponses;
import racingcar.parser.Parser;
import racingcar.view.InputView;

public class Controller {
    public static void run(){
        String input = InputView.requestCarNames();
        Cars cars = Cars.create(input);

        String requestRoundCount = InputView.requestRoundCount();
        int roundCount = Parser.parsedRoundCountRequest(requestRoundCount);

        startRounds(cars, roundCount);


    }


    private static void startRounds(Cars cars, int roundCount) {
        InputView.responseMessage();

        range(0, roundCount)
                .mapToObj(round -> cars)
                .forEach(Controller::playRound);
    }


    private static void playRound(Cars cars){
        cars.playOneRound();

        RoundResponses roundResponses = cars.buildRoundResponses();
        InputView.printList(roundResponses.getResponses());

    }
}
