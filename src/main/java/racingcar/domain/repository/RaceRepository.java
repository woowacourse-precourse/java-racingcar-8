package racingcar.domain.repository;

import racingcar.domain.entity.Car;

import java.util.*;

public class RaceRepository implements Repository{


    Map<String, Car> carDistances = new HashMap<>();

    public Car findCarByName(String name) {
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
                .forEach(
                        car -> carDistances.put(car.getName(), car)
                );
    }

    public int findMaxDistance() {


        int maxValue = carDistances.values().stream()
                .mapToInt(car -> car.getDistance())
                .max()
                .getAsInt();

        return maxValue;
    }

    public List<String> findAllMaxCarName() {

        int maxDistance = findMaxDistance();

        return carDistances.values()
                .stream()
                .filter(car -> car.isWinner(maxDistance))
                .map(car -> car.getName())
                .toList();
    }

}
