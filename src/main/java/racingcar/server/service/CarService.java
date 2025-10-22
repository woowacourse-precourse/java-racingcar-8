package racingcar.server.service;

import java.util.List;
import racingcar.server.port.out.CarRepository;

public class CarService {
    private final CarRepository repository;

    public CarService(CarRepository repository) {
        this.repository = repository;
    }

    public void save(List<String> names) {
        repository.save(names);
    }
}
