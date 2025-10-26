package racingcar.service;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Car;
import racingcar.domain.RaceGame;
import racingcar.util.RandomNumberGenerator;

public class RaceGameService {
    private final RandomNumberGenerator randomNumberGenerator;
    private RaceGame raceGame;

    public RaceGameService() {
        this.randomNumberGenerator = new RandomNumberGenerator();
    }

    public List<Car> createRace(List<String> carNames) {
        List<Car> cars = createCars(carNames);
        this.raceGame = new RaceGame(cars, randomNumberGenerator);
        return cars;
    }

    public void playOneRound() {
        raceGame.moveAll();
    }

    public List<String> getWinners() {
        return raceGame.getWinners();
    }

    private List<Car> createCars(List<String> carNames) {
        return carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }
}
