package racingcar.server.service;

import java.util.List;
import racingcar.server.domain.Car;
import racingcar.server.domain.Position;
import racingcar.server.port.out.CarDao;
import racingcar.server.port.out.CarEntity;
import racingcar.server.port.out.CarRepository;

public class CarService{
    private final CarRepository repository;

    public CarService(CarRepository repository) {
        this.repository = repository;
    }

    public void save(List<Car> cars) {
        repository.save(
                cars.stream()
                        .map(car->new CarEntity(car.getName(),car.getPositionValue()))
                        .map(CarDao.class::cast)
                        .toList()
        );
    }
    public List<Car> findAll() {
        return repository.findAll()
                .stream().map(carDao -> new Car(carDao.getName(),new Position(carDao.getPosition())))
                .toList();
    }
}
