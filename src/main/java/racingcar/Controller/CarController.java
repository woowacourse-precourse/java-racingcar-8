package racingcar.Controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.Service.CarService;
import racingcar.Service.InputValidation;

public class CarController {
    private final CarService carService;

    public CarController(CarService carService){
        this.carService = carService;
    }

    public String inputCarName(){
        String carNames = Console.readLine();
        InputValidation.checkIsEmpty(carNames);
        return carNames;
    }
}
