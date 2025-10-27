package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.service.CarService;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

public class CarController {

    private final ConsoleInput consoleInput;
    private final ConsoleOutput consoleOutput;
    private final CarService carService;

    public CarController(ConsoleInput consoleInput, ConsoleOutput consoleOutput, CarService carService) {
        this.consoleInput = consoleInput;
        this.consoleOutput = consoleOutput;
        this.carService = carService;
    }

    public void run() {
        // 입력 받기
        String carNames = consoleInput.readCarName();
        int repeatCnt = consoleInput.readCarNumber();

        // 자동차 리스트 만들기
        List<Car> cars = carService.makeCarList(carNames);

        // 자동차 전진시키기
        carService.startRace(cars, repeatCnt);

        //우승자 판별하기
        List<String> winners = carService.findWinner(cars);

        //결과 출력하기
        consoleOutput.printFinalWinner(winners);
    }
}
