package racingcar.server.service;

import java.util.List;
import java.util.Map;
import racingcar.server.port.out.CarDao;
import racingcar.server.port.out.CarRepository;

class SpyTestCarRepository implements CarRepository {
    private final Map<String, CarDao> dataBase;

    SpyTestCarRepository(Map<String, CarDao> dataBase) {
        this.dataBase = dataBase;
    }

    @Override
    public void save(List<CarDao> cars) {
        cars.forEach(car -> dataBase.put(car.getName(), car));
    }

    @Override
    public List<CarDao> findAll() {
        return List.copyOf(dataBase.values());
    }
}