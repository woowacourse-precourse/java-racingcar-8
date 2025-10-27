package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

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

    public void start() {
        roundCount.forEachRound(round -> {
            cars.moveAll();
            cars.printStatus();
        });
    }

    public void printResult() {
        List<Car> winners = cars.findWinners();
        String winnerNames = winners.stream()
                .map(Car::nameAsString)
                .collect(Collectors.joining(", "));

        System.out.println("최종 우승자 : " + winnerNames);
    }
}
