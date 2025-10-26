package racingcar.domain.repository;

import racingcar.domain.entity.Car;

import java.util.List;
import java.util.Set;

public interface Repository {


    Car findCarByName(String name);

    Set<String> findAllName();

    void save(String name, Car car);

    void saveAll(List<Car> cars);

    int findMaxDistance();

    List<String> findAllMaxCarName();
}
