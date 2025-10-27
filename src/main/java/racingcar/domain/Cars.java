package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }

    public void advanceAll(List<Boolean> moveFlags) {
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            boolean canMove = moveFlags.get(i);
            car.move(canMove);
        }
    }

    public List<CarSnapshot> snapshot() {
        List<CarSnapshot> snapshotList = new ArrayList<>(cars.size());
        for (Car car : cars) {
            snapshotList.add(car.toSnapshot());
        }
        return snapshotList;
    }

    public List<Car> getCarsView() {
        return Collections.unmodifiableList(cars);
    }

    public int size() {
        return cars.size();
    }
}
