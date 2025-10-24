package racingcar.repository;

import racingcar.entity.Car;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CarRepository {


    Map<String, Integer> carDistances = new HashMap<>();


    public void updateDistance(String name) {
        carDistances.put(name, carDistances.getOrDefault(name, 0) + 1);
    }

    public int findDistanceByName(String name) {
        return carDistances.get(name);
    }


    public Set<String> findAllName() {
        return carDistances.keySet();
    }

    public void init(String name) {
        carDistances.put(name, 0);
    }


    public int findMaxValue() {

        int maxValue = carDistances.values().stream()
                .mapToInt(i -> i)
                .max()
                .getAsInt();

        return maxValue;
    }

    public List<String> findAllMaxCar() {

        int maxValue = findMaxValue();

        return carDistances.entrySet()
                .stream()
                .filter(i -> i.getValue() == maxValue)
                .map(i -> i.getKey())
                .toList();
    }



    public void updateDistance(List<Car> cars) {
        cars.stream()
                .forEach(car -> carDistances.put(car.getName(), car.getDistance()));
    }
}
