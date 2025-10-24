package racingcar;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> carNames, MoveStrategy moveStrategy) {
        validateDuplicateNames(carNames);
        this.cars = createCars(carNames, moveStrategy);
    }

    private void validateDuplicateNames(List<String> names) {
        Set<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    private List<Car> createCars(List<String> carNames, MoveStrategy moveStrategy) {
        List<Car> createdCars = new ArrayList<>();
        for (String carName : carNames) {
            createdCars.add(new Car(carName, moveStrategy));
        }
        return createdCars;
    }

    public void moveAll() {
        for (Car car : cars) {
            car.tryMove();
        }
    }

    public List<String> findWinners() {
        int maxPosition = findMaxPosition();
        return getWinnerNames(maxPosition);
    }

    private int findMaxPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    private List<String> getWinnerNames(int maxPosition) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
}
