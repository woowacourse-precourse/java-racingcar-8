package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.service.RacingCarGameService;
import racingcar.view.input.CarsInputView;
import racingcar.view.input.RoundInputView;
import racingcar.view.ouput.ConsoleOutputView;

public class RacingCarGameController {

    private final CarsInputView carsInputView;
    private final RoundInputView roundInputView;
    private final ConsoleOutputView outputView;
    private final RacingCarGameService racingCarGameService;

    public RacingCarGameController(
            CarsInputView carsInputView,
            RoundInputView roundInputView,
            ConsoleOutputView outputView,
            RacingCarGameService racingCarGameService
    ) {
        this.carsInputView = carsInputView;
        this.roundInputView = roundInputView;
        this.outputView = outputView;
        this.racingCarGameService = racingCarGameService;
    }

    public void run() {
        Cars cars = new Cars(carsInputView.generateInputList());
        int totalRounds = roundInputView.generateRoundNumber();

        outputView.printStartMessage();

        for (int i = 0; i < totalRounds; i++) {
            racingCarGameService.moveCars(cars);
            outputView.printRoundResult(cars);
        }

        outputView.printFinalResult(cars, racingCarGameService.getMaxStep(cars));
    }
}