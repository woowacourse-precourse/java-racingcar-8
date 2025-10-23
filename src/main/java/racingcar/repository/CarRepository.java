package racingcar.repository;

import java.util.HashMap;
import java.util.Map;

public class CarRepository {


    Map<String, Integer> cars = new HashMap<>();


    public void save(String name) {
        cars.put(name, cars.getOrDefault(name, 0) + 1);
    }

    public int findByName(String name) {
        return cars.get(name);
    }
}
