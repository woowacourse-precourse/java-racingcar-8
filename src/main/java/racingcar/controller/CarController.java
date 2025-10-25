package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.Messages;
import racingcar.service.CarService;
import racingcar.util.PrintUtil;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

public class CarController {

    private final CarService carService;
    private final PrintUtil printProxy;

    public CarController(CarService carService, PrintUtil printProxy) {
        this.carService = carService;
        this.printProxy = printProxy;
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
