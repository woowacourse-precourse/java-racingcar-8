package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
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

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        System.out.println("시도할 횟수는 몇 회인가요?");
        int attemptCount = Integer.parseInt(Console.readLine());


        carService.racing(input, attemptCount);

        printProxy.printResult();

        String result = carService.allMaxDistanceCarsWithDelimiter();

    }


}
