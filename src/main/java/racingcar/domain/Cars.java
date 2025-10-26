package racingcar.domain;

import racingcar.util.RandomNumberGenerator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Car> getCars() {
        return cars;
    }

    public int getMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    public List<String> getWinnerNames() {
        int maxPosition = getMaxPosition();
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    // Cars 정적 팩토리 메서드
    public static Cars from(List<String> names) {
        validateNames(names);
        List<Car> cars = names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
        return new Cars(cars);
    }

    private static void validateNames(List<String> names) {
        // 빈 리스트 검증
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("차 이름은 1개 이상이어야 합니다.");
        }
        // 자동차 이름 중복 검증
        Set<String> duplicates = new HashSet<>();
        for (String name : names) {
            if (!duplicates.add(name)) {
                throw new IllegalArgumentException("차 이름은 중복될 수 없습니다.");
            }
        }
    }

    public void moveAll(List<Boolean> movables) {
        if (movables.size() != cars.size()) {
            throw new IllegalArgumentException("차 개수와 movables 수는 같아야 합니다.");
        }
        for (int i = 0; i < cars.size(); i++) {
            if (movables.get(i)) {
                cars.get(i).move();
            }
        }
    }

    public void moveAll(RandomNumberGenerator generator) {
        for (Car car : cars) {
            int number = generator.generate();
            if (number >= 4) {
                car.move();
            }
        }
    }
}
