package racingcar.repository;

import racingcar.entity.Car;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CarRepository {


    Map<String, Car> carDistances = new HashMap<>();

    public Car findDistanceByName(String name) {
        return carDistances.get(name);
    }

    public Set<String> findAllName() {
        return carDistances.keySet();
    }

    public void save(String name, Car car) {
        carDistances.put(name, car);
    }

    public void saveAll(List<Car> cars) {

        cars.stream()
                .forEach(car -> carDistances.put(car.getName(), car));
    }


    public int findAllMaxCars() {

        int maxValue = carDistances.values().stream()
                .mapToInt(car -> car.getDistance())
                .max()
                .getAsInt();

        return maxValue;
    }

    public List<String> findAllMaxCarName() {

        int maxValue = findAllMaxCars();

        return carDistances.values()
                .stream()
                .filter(car -> car.getDistance() == maxValue)
                .map(car -> car.getName())
                .toList();
    }

}
