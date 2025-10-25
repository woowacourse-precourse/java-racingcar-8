package racingcar.controller;

import racingcar.domain.Car;
import racingcar.service.RacingCarService;
import racingcar.view.InputView;

import java.util.List;

public class RacingCarController {
    private final InputView inputView;
    private final RacingCarService racingCarService;

    public RacingCarController(InputView inputView, RacingCarService racingCarService) {
        this.inputView = inputView;
        this.racingCarService = racingCarService;
    }

    public void start() {
        String inputName = inputView.scanInputName();
        int Count = inputView.scanInputCount();
        List<Car> cars = racingCarService.parseCarName(inputName);
    }
}


