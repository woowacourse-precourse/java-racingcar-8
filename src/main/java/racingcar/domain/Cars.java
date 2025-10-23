package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.strategy.RandomMoveStrategy;

public class Cars {
    private static final String DUPLICATED_NAME_ERROR_MESSAGE = "자동차의 이름은 중복될 수 없습니다.";

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        validateDuplicated(cars);
        this.cars = cars;
    }

    private void validateDuplicated(List<Car> cars) {
        int nonDuplicatedSize = cars.stream()
                .map(Car::getCarName)
                .collect(Collectors.toSet())
                .size();
        if (cars.size() != nonDuplicatedSize) {
            throw new IllegalArgumentException(DUPLICATED_NAME_ERROR_MESSAGE);
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public void moveAll(RandomMoveStrategy randomMoveStrategy) {
        cars.forEach(car -> car.moveOrStop(randomMoveStrategy.generateRandomNumber()));
    }

    public RaceWinners getRaceWinners() {
        List<Car> winners = cars.stream()
                .filter(car -> car.isWinner(getMaxPosition()))
                .toList();
        return new RaceWinners(winners);
    }

    private int getMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }
}
