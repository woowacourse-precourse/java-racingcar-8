package racingcar.presentation.controller;

import racingcar.presentation.view.Messages;
import racingcar.domain.service.RacingGameService;
import racingcar.presentation.view.ConsoleInput;
import racingcar.presentation.view.ConsoleOutput;

public class RacingGameController {

    private final RacingGameService carService;

    public RacingGameController(RacingGameService carService) {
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
