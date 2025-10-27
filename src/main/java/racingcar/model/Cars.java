package racingcar.model;

import racingcar.utils.CarNameValidator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> carNames) {
        CarNameValidator.validate(carNames);
        this.cars = createCars(carNames);
    }

    private List<Car> createCars(List<String> carNames) {
        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public void moveAll() {
        for (Car car : cars) {
            car.tryMove();
        }
    }

     // 가장 많이 이동한 자동차를 우승자로 선정
    public List<Car> getWinners() {
        // 1. 최대 위치 찾기
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }

        // 2. 최대 위치와 같은 자동차를 우승자로 선정
        List<Car> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car);
            }
        }

        return winners;
    }

}
