package controller;

import view.ConsoleView;

public class RacingController {

    private final ConsoleView consoleView;

    public RacingController(ConsoleView consoleView) {
        this.consoleView = consoleView;
    }

    public void run() {
        try {
            consoleView.inputCarNames();
            consoleView.inputTryCount();
            //validate input
            //create car instance
        } catch (RuntimeException e) {
            consoleView.printErrorMessage(e);
            throw e;
        }

        //System.print("실행 결과")

        /*
         *for ~tryCount
         *  racingService.move
         *  consoleView.printRaceResult(List<Cars>);
         */
    }

}
