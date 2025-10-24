package racingcar.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CarRepository {

    private static final CarRepository carRepository = new CarRepository();

    private CarRepository() {}

    public static CarRepository getInstance() {
        return carRepository;
    }

    Map<String, Integer> cars = new HashMap<>();


    public void save(String name) {
        cars.put(name, cars.getOrDefault(name, 0) + 1);
    }

    public int findDistanceByName(String name) {
        return cars.get(name);
    }


    public Set<String> findAllName() {
        return cars.keySet();
    }

    public void init(String name) {
        cars.put(name, 0);
    }


    public int findMaxValue() {

        int maxValue = cars.values().stream()
                .mapToInt(i -> i)
                .max()
                .getAsInt();

        return maxValue;
    }

    public List<String> findAllMaxCar() {

        int maxValue = findMaxValue();

        return cars.entrySet()
                .stream()
                .filter(i -> i.getValue() == maxValue)
                .map(i -> i.getKey())
                .toList();
    }


}
