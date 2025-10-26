package service;

import domain.Car;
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

    // car 객체를 만들어 레포지토리에 저장하는 메소드
    public void saveCars(List<String> carNames) {
        for (String carName : carNames) {
            carRepository.saveCar(createCar(carName));
        }
    }


    private static Car createCar(String carName) {
        return new Car(carName);
    }

}
