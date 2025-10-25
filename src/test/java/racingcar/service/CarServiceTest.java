package racingcar.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.repository.CarRepository;

class CarServiceTest {


    private CarService carService;
    private CarRepository carRepository;


    @BeforeEach
    void setUp() {
        carRepository = new CarRepository();
        carService = new CarService(carRepository);
    }


    @Test
    @DisplayName("")
    void








}