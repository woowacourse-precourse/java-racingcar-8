package service;

import domain.InputValidator;
import java.util.List;
import repository.CarRepository;

public class RacingService {

    private final CarRepository carRepository;
    private final InputValidator inputValidator;

    public RacingService(CarRepository carRepository, InputValidator inputValidator) {
        this.carRepository = carRepository;
        this.inputValidator = inputValidator;
    }

    public void checkInputValidity(List<String> carNames, int tryCount) {
        inputValidator.validateCarName(carNames);
        inputValidator.validateTryCount(tryCount);
    }

}
