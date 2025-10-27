package racingcar.entity;

import racingcar.Config;
import racingcar.exception.ExceptionUtil;
import racingcar.exception.RaceValidationError;
import racingcar.util.RandomNumberGenerator;

import java.util.ArrayList;
import java.util.List;

public class Race {
    private final List<Car> cars;
    private final RaceHistory raceHistory;

    private Race() {
        this.cars = null;
        this.raceHistory = null;
    }

    public Race(List<Car> cars, RaceHistory raceHistory) {
        this.cars = cars;
        this.raceHistory = raceHistory;
        validate(cars);
    }

    public RaceHistory getRaceHistory() {
        return raceHistory;
    }

    public List<String> getWinners() {
        int maxPosition = this.cars
                .stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElseThrow(IllegalStateException::new);

        return this.cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();
    }

    public void runSingleRound(RandomNumberGenerator randomNumberGenerator) {
        for(Car car : cars) {
            car.move(randomNumberGenerator.pickRandomNumberInRange(Config.RANDOM_NUMBER_BEGIN.getValue(), Config.RANDOM_NUMBER_END.getValue()));
        }
        this.raceHistory.addRound(cars);
    }


    private void validate(List<Car> cars) {
        if(cars == null) {
            ExceptionUtil.throwIllegalArgumentException(RaceValidationError.CARS_NULL);
        } else if(Config.NUMBER_OF_CAR_LIMIT.getValue() < cars.size()) {
            ExceptionUtil.throwIllegalArgumentException(RaceValidationError.CARS_EXCEED_LIMIT);
        } else if(cars.stream().map(Car::getName).distinct().count() != cars.size()) {
            ExceptionUtil.throwIllegalArgumentException(RaceValidationError.CARS_DUPLICATE_NAME);
        }
    }


}
