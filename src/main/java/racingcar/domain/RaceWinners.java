package racingcar.domain;

import java.util.List;

public class RaceWinners {
    private final List<Car> winners;

    public RaceWinners(List<Car> winners) {
        this.winners = winners;
    }

    public List<Car> getWinners() {
        return winners;
    }

    public List<String> getWinnersNames() {
        return winners.stream()
                .map(Car::getCarName)
                .toList();
    }
}
