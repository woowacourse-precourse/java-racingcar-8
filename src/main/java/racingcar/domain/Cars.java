package racingcar.domain;

import racingcar.port.NumberPicker;
import racingcar.domain.rule.MovementRule;

import java.util.ArrayList;
import java.util.List;

public class Cars {
    private final List<Car> carList;

    public Cars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name));
        }
        this.carList = List.copyOf(cars);
    }

    public void raceOneRound(MovementRule movementRule, NumberPicker numberPicker) {
        for (Car car : carList) {
            int num = numberPicker.nextRace();
            car.moveFront(movementRule.canMove(num));
        }
    }

    public List<Car> getCarList() {
        return carList;
    }

    public int maxPosition() {
        int max = 0;
        for (Car car : carList) {
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        return max;
    }

    public List<String> getWinnerName() {
        int maxPosition = maxPosition();
        return carList.stream()
                .filter(c -> c.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();
    }
}
