package racingcar.service;

import racingcar.repository.CarRepository;

public class RacingService {

    private final CarRepository carRepository;
    public RacingService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }
}
