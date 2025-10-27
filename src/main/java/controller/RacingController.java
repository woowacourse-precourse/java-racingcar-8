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
        int tryCount;

        try {
            carNames = consoleView.inputCarNames();
            tryCount = consoleView.inputTryCount();
            racingService.checkInputValidity(carNames, tryCount);
        } catch (RuntimeException e) {
            consoleView.printErrorMessage(e);
            throw e;
        }

        racingService.saveCars(carNames);

        System.out.println("\n실행 결과");

        for (int i = 0; i < tryCount; i++) {
            List<String> result = racingService.getRaceResult();
            consoleView.printRaceResult(result);
        }

        List<String> winners = racingService.getWinners();
        consoleView.printWinners(winners);
    }

}
