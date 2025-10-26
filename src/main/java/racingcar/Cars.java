package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Cars {
    private List<Car> cars = new ArrayList<>();

    public void addCar(List<String> carsName) {
        for (String carName : carsName) {
            Car car = new Car(carName);
            this.cars.add(car);
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<String> Winner() {
        int mostMoveCount = 0;
        List<String> winner = new ArrayList<>();
        for (Car car : cars) {
            if (car.getStateCount() > mostMoveCount) {
                mostMoveCount = car.getStateCount();
            }
        }
        for (Car car : cars) {
            if (car.getStateCount() == mostMoveCount) {
                winner.add(car.getName());
            }
        }
        return winner;
    }
}
