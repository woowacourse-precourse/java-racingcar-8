package racingcar.controller;


import racingcar.view.InputView;

public class Controller {
    public void run(){
        String carNames = InputView.requestCarNames();

        String roundCount = InputView.requestRoundCount();
    }

}
