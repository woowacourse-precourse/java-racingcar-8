package racingcar.controller;

import racingcar.view.*;
import racingcar.model.*;

public class RacingController {
    public void run() {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        String names = inputView.readName();
        int trynumber = inputView.readNumber();
        CarArray carArray = new CarArray(names);
        for (int i = 0; i < trynumber; i++) {
            carArray.moveAll();
            outputView.printRacing(carArray.getInfo());
        }
        outputView.printWinner(carArray.getWinner());
    }
}
