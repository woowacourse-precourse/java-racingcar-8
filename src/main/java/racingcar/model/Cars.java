package racingcar.model;

import racingcar.dto.CarStatementDTO;

import java.util.ArrayList;
import java.util.List;

public class Cars {
    private List<Car> cars;

    public Cars(List<String> carNames) {
        validate(carNames);
        this.cars = carNames.stream()
                .map(Car::new)
                .toList();
    }

    public List<Car> getCars() {
        return this.cars;
    }

    private void validate(List<String> carNames) {
        if (carNames.size() <= 1) {
            throw new IllegalArgumentException("자동차는 2대 이상");
        }

        long uniqueNameCount = carNames.stream().distinct().count();
        if (uniqueNameCount != carNames.size()) {
            throw new IllegalArgumentException("중복 이름 불가");
        }
    }

    public void moveAll(NumberGenerator numberGenerator) {
        cars.stream()
                .forEach(car -> car.moveOrPause(numberGenerator));
    }

    public List<Integer> getAllDistance() {
        return cars.stream()
                .map(Car::getDistance)
                .toList();
    }

    public List<String> winner() {
        int maxDistance = cars.stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .map(Car::getName)
                .toList();
    }

    public List<CarStatementDTO> getStatements() {
        return cars.stream()
                .map(car -> new CarStatementDTO(car.getName(), car.getDistance()))
                .toList();
    }
}
