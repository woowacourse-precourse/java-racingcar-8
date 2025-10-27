package racingcar.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.domain.Car;
import racingcar.repository.CarRepository;

public class RacingService {

    private final CarRepository carRepository;

    public RacingService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void saveCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for(String carName : carNames) {
            Car car = new Car(carName);
            cars.add(car);
        }
        carRepository.saveAll(cars);
    }

}
