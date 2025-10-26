package racingcar.Controller;

import racingcar.Service.CarService;

public class CarController {
    private final CarService carService;

    public CarController(CarService carService){
        this.carService = carService;
    }
}
