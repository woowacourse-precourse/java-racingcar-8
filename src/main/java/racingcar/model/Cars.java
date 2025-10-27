package racingcar.model;

import com.sun.jdi.IntegerType;
import java.util.ArrayList;
import java.util.List;

public record Cars(List<Car> cars) {
    public Cars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }

    public static Cars formNames(List<String> names) {
        List<Car> carList = new ArrayList<>();
        for (String name : names) {
            carList.add(new Car(name));
        }
        return new Cars(carList);
    }

    public void runRound(int randomNumber) {
        for (Car car : cars) {
            car.moveForward(randomNumber);
        }
    }

    public List<String> findWinnerNames() {
        int maxPosition = findMaxPosition();
        List<String> winners = new ArrayList<>();

        for (Car car : this.cars) {
            if (car.isPosition(maxPosition)) {
                winners.add(car.getName());
            }
        }
        return List.copyOf(winners);
    }

    public int findMaxPosition() {
        int maxPosition = Integer.MIN_VALUE;
        for (Car car : this.cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }
}
