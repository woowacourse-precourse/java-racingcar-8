package racingcar.controller;

import racingcar.view.InputView;

public class RacingCarController {
    private final InputView inputView;

    public RacingCarController(InputView inputView){
        this.inputView = inputView;
    }

    public void start(){
        String inputName = inputView.scanInputName();
        int Count = inputView.scanInputCount();
    }
}
