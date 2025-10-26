package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 리스트는 비어있을 수 없습니다.");
        }
        this.cars = new ArrayList<>(cars);
    }

    public void moveAll(List<Integer> numbers) {
        if (numbers.size() != cars.size()) {
            throw new IllegalArgumentException("숫자 리스트와 자동차 수가 일치하지 않습니다.");
        }
        for (int i = 0; i < cars.size(); i++) {
            cars.get(i).move(numbers.get(i));
        }
    }

    public List<String> getWinners() {
        int max = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
        return cars.stream()
                .filter(car -> car.getPosition() == max)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
}
