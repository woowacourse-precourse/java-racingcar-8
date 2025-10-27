package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class Cars {
    private static final int RANDOM_START_NUMBER = 0;
    private static final int RANDOM_END_NUMBER = 9;
    private final List<Car> cars;

    public Cars(CarNames carNames) {
        this.cars = carNames.getNames().stream()
                .map(Car::new)
                .toList();
    }

    public List<Car> getCars() {
        return cars;
    }

    public void playOneRound() {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(RANDOM_START_NUMBER, RANDOM_END_NUMBER);
            car.move(randomNumber);
        }
    }

    public List<String> findWinners() {
        Position maxPosition = findMaxPosition();
        return cars.stream()
                .filter(car -> car.getPosition().equals(maxPosition))
                .map(Car::getName)
                .toList();
    }

    private Position findMaxPosition() {
        return cars.stream()
                .map(Car::getPosition)
                .max(Position::compareTo)
                .orElse(new Position());
    }
}
