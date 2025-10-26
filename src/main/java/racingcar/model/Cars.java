package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.dto.Winners;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public static Cars of(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(Car.from(carName));
        }
        return new Cars(cars);
    }

    public void runRound() {
        for (Car car : cars) {
            car.tryMove(Randoms.pickNumberInRange(0, 9));
        }
    }

    public Winners getWinners() {
        int winningPosition = findLeadingPosition();
        return new Winners(
                cars.stream()
                        .filter(car -> car.getPosition() == winningPosition)
                        .map(Car::getName)
                        .toList()
        );
    }

    private int findLeadingPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }
}
