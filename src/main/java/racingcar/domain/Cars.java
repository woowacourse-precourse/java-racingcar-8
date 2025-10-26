package racingcar.domain;

import racingcar.utils.RandomGenerator;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> carNames) {
        if (carNames == null || carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 목록이 비어 있습니다.");
        }
        this.cars = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public void moveAll() {
        for (Car car : cars) {
            int random = RandomGenerator.generate();
            car.move(random);
        }
    }

    public List<String> getRoundStatus() {
        return cars.stream()
                .map(Car::printStatus)
                .collect(Collectors.toList());
    }

    public List<String> getWinners() {
        if (cars.isEmpty()) {
            throw new IllegalArgumentException("우승자를 판별할 자동차 데이터가 없습니다.");
        }

        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("자동차 위치 데이터가 없습니다."));

        List<String> winners = cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());

        if (winners.isEmpty()) {
            throw new IllegalArgumentException("우승자를 판별할 수 없습니다.");
        }

        return winners;
    }

    public List<Car> getCars() {
        return cars;
    }
}
