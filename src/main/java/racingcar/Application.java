package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import racingcar.controller.RaceDirector;
import racingcar.controller.RaceRequest;
import racingcar.controller.RaceResult;
import racingcar.domain.Car;
import racingcar.domain.Engine;
import racingcar.domain.Rule;
import racingcar.domain.RuleBasedEngine;
import racingcar.domain.ThresholdRule;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    private static final int MOVING_FORWARD_RULE  = 4;

    public static void main(String[] args) {

        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        RaceRequest raceRequest = inputView.askRaceRequest();


        List<String> carNames = Arrays.stream(raceRequest.getCarNames()).toList();
        int attempts = raceRequest.getAttempts();
        int trackLength = raceRequest.getTrackLength();
        Rule raceRule = new ThresholdRule(MOVING_FORWARD_RULE);
        Engine raceEngine = new RuleBasedEngine(raceRule);

        List<Car> cars = new ArrayList<>();
        for (String name : raceRequest.getCarNames()) {
            cars.add(new Car(name, raceEngine));
        }

        RaceDirector raceDirector = new RaceDirector();
        RaceResult raceResult = raceDirector.runRace(
                cars,
                attempts,
                trackLength
        );

        outputView.print(raceResult);
    }
}
