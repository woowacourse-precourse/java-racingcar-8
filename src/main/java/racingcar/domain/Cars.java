package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> names) {
        this.cars = createCars(names);
    }

    private List<Car> createCars(List<String> names) {
        List<Car> createdCars = new ArrayList<>();
        for (String name : names) {
            createdCars.add(new Car(name));
        }
        return createdCars;
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars); // 불변 리스트 반환
    }
}
