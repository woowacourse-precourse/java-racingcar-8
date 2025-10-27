package racingcar.controller;

import racingcar.model.Splitter;
import racingcar.view.InputView;

import java.util.List;

public class Controller {
    private static InputView inputView = new InputView();
    private static Splitter splitter = new Splitter();

    public void run(){
        List<String> carNames = splitter.carNames(inputView.inputCarNames());

    }
}
