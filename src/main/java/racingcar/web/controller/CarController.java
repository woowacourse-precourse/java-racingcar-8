package racingcar.web.controller;

import racingcar.web.view.Messages;
import racingcar.domain.service.CarService;
import racingcar.web.view.ConsoleInput;
import racingcar.web.view.ConsoleOutput;

public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }


    public void run() {

        ConsoleOutput.printNameInputPrompt();
        String input = ConsoleInput.readCarNames();
        ConsoleOutput.printAttemp();
        int attemptCount = ConsoleInput.readAttempt();

        // 서비스 로직 시작
        carService.initCars(input, attemptCount);
        System.out.println(Messages.FINAL_WINNER + carService.getFinalWinners());
    }


}
