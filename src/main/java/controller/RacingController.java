package controller;

import java.util.List;
import service.RacingService;
import view.ConsoleView;

public class RacingController {

    private final ConsoleView consoleView;
    private final RacingService racingService;

    public RacingController(ConsoleView consoleView, RacingService racingService) {
        this.consoleView = consoleView;
        this.racingService = racingService;
    }

    public void run() {
        List<String> carNames;

        try {
            carNames = consoleView.inputCarNames();
            int tryCount = consoleView.inputTryCount();
            racingService.checkInputValidity(carNames, tryCount);
        } catch (RuntimeException e) {
            consoleView.printErrorMessage(e);
            throw e;
        }

        //create car instance
        racingService.saveCars(carNames);

        //System.print("실행 결과")

        /*
         *for ~tryCount
         *  racingService.move
         *  consoleView.printRaceResult(List<Cars>);
         */
    }

}
