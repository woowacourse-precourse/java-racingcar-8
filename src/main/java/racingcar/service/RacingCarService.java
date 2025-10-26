package racingcar.service;

import static racingcar.domain.CarFactory.createCars;

import java.util.List;
import racingcar.repository.RaceHistory;
import racingcar.domain.Car;
import racingcar.generator.NumberGenerator;

public class RacingCarService {

    private final NumberGenerator numberGenerator;

    public RacingCarService(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public RaceHistory startRace(List<String> carNames, Integer attempt) {
        List<Car> cars = createCars(carNames);
        RaceHistory raceHistory = new RaceHistory();

        for (int i = 0; i < attempt; i++) {
            playOneRound(cars);
            raceHistory.recordRound(cars);
        }

        return raceHistory;
    }

    private void playOneRound(List<Car> cars) {
        for (Car car : cars) {
            car.tryToMove(numberGenerator.generate());
        }
    }

}
