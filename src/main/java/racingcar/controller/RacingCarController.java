package racingcar.controller;

import racingcar.controller.command.Input;
import racingcar.domain.Cars;
import racingcar.service.RacingCarService;
import racingcar.view.InputView;

public class RacingCarController {

    private final InputView inputView;
    private final RacingCarService racingCarService;

    public RacingCarController(InputView inputView, RacingCarService racingCarService) {
        this.inputView = inputView;
        this.racingCarService = racingCarService;
    }

    public void run() {
        Input input = new Input(inputView.getCarNames(), inputView.getTryRound());
        Cars cars = racingCarService.createCars(input);
        racingCarService.createRacingGame(cars, input.getTryRound());
    }
}
