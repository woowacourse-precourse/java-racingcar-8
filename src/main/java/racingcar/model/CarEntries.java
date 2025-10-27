package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class CarEntries {
    private List<Car> cars;

    public CarEntries() {
        cars = new ArrayList<>();
    }

    public boolean addCar(Car car) {
        return cars.add(car);
    }

    public List<Car> getMaxMovingCars() {
        int maxMoving = getMaxMoving();

        return cars.stream()
                .filter(car -> car.getMoving() == maxMoving)
                .toList();
    }

    private int getMaxMoving() {
        return cars.stream()
                .mapToInt(Car::getMoving)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("저장된 차들이 없습니다."));
    }

    public List<Car> getCars() {
        return cars;
    }
}
