package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.service.RacingCarService;
import racingcar.validator.CarNameValidator;
import racingcar.validator.RoundNumValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingCarController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final RacingCarService racingCarService = new RacingCarService();

    public void run() {
        String carNames = inputView.getCarNames();
        CarNameValidator.validate(carNames);

        String input = inputView.getRoundNum();
        int roundNum = RoundNumValidator.validate(input);

        Cars cars = new Cars(carNames);
        racingCarService.play(cars, roundNum, outputView);
        racingCarService.announceWinners(cars, outputView);
    }
}
