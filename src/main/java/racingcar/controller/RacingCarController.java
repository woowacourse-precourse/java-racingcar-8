package racingcar.controller;

import racingcar.service.CarRacingService;
import racingcar.view.OutputView;
import racingcar.view.UserView;

import java.util.List;

public class RacingCarController {
    private final OutputView outputView = new OutputView();
    private final UserView userView = new UserView();
    private final CarRacingService carRacingService = new CarRacingService();

    public void run() {
        List<String> cars = userView.inputCar();
        int tryCount = userView.inputTryCount();

        carRacingService.init(cars, tryCount);
        carRacingService.start();

        outputView.process();
        List<String> winners = carRacingService.getWinners();
        outputView.finalWinners(winners);
    }
}
