package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {

    private final Cars cars;
    private final RoundCount roundCount;

    private RacingGame(Cars cars, RoundCount roundCount) {
        this.cars = cars;
        this.roundCount = roundCount;
    }

    public static RacingGame of(Cars cars, RoundCount roundCount) {
        return new RacingGame(cars, roundCount);
    }

    public List<List<String>> play() {
        List<List<String>> roundResults = new ArrayList<>();

        roundCount.forEachRound(round -> {
            cars.moveAll();
            roundResults.add(cars.statusLines());
        });

        return roundResults;
    }

    public List<String> winnerNames() {
        return cars.findWinners().stream()
                .map(Car::nameAsString)
                .toList();
    }
}
