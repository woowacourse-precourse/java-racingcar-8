package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import racingcar.model.Car;

public class GameService {
    private final static int MIN_RANDOM_RANGE = 0;
    private final static int MAX_RANDOM_RANGE = 9;

    private final List<Car> cars;

    public GameService() {
        cars = new ArrayList<>();
    }

    public void makeCars(String input) {
        String[] carNames = input.split(",");
        for (String name : carNames) {
            cars.add(new Car(name));
        }
    }

    public void playOneRound() {
        for (Car car : cars) {
            car.moveIfPossible(Randoms.pickNumberInRange(MIN_RANDOM_RANGE, MAX_RANDOM_RANGE));
        }
    }

    public List<String> calculateResult() {
        int maxDistance = cars.stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .map(Car::getName)
                .toList();
    }

    public List<Car> getCars() {
        return cars;
    }

}
