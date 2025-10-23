package racingcar.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CarRepository {


    Map<String, Integer> cars = new HashMap<>();


    public void save(String name) {
        cars.put(name, cars.getOrDefault(name, 0) + 1);
    }

    public int findByName(String name) {
        return cars.get(name);
    }


    public Set<String> findAllName() {
        return cars.keySet();
    }


    public int findMaxValue() {

        int maxValue = map.values().stream()
                .mapToInt(i -> i)
                .max()
                .getAsInt();

        return maxValue;
    }


}
