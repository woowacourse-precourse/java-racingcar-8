package racingcar.controller;

import racingcar.view.InputView;

import java.util.List;

public class RacingGameController {

    public void run(){
        List<String> carNames = InputView.readCarNames();

        int tryCount = InputView.readTryCount();

        System.out.println(tryCount);
    }
}
