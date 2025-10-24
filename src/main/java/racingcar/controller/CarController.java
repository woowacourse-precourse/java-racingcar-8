package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.Messages;
import racingcar.service.CarService;
import racingcar.view.PrintProxy;

import java.util.List;

public class CarController {

    private final static CarController carController = new CarController(CarService.getInstance(), PrintProxy.getInstance());

    private final CarService carService;
    private final PrintProxy printProxy;

    private CarController(CarService carService, PrintProxy printProxy) {
        this.carService = carService;
        this.printProxy = printProxy;
    }

    public static CarController getInstance() {
        return carController;
    }


    public void run() {

        System.out.println(Messages.PROMPT_NAMES);
        String input = Console.readLine();
        System.out.println(Messages.ATTEMPTS);
        int attemptCount = Integer.parseInt(Console.readLine());

        // 서비스 로직 시작
        carService.startRace(input, attemptCount);
        System.out.println(Messages.FINAL_WINNER + carService.getFinalWinners());
    }


}
