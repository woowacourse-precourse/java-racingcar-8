package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.Messages;
import racingcar.repository.CarRepository;
import racingcar.service.CarService;
import racingcar.util.Validator;
import racingcar.view.PrintProxy;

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


        carService.racing(input, attemptCount);


        String result = carService.allMaxDistanceCarsWithDelimiter();

    }


}
