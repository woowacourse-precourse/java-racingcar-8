package racingcar.service;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.RaceGame;

public class RaceGameService {

    public RaceGame startGame(List<String> carNames, int roundCount) {
        return RaceGame.create(carNames, roundCount);
    }

    public List<Car> playRound(RaceGame raceGame) {
        return raceGame.playRound();
    }

    public List<String> findWinners(RaceGame raceGame) {
        return raceGame.findWinners().stream()
                .map(Car::getName)
                .toList();
    }
}
