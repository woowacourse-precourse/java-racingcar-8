package racingcar.controller;


import java.util.List;
import racingcar.domain.Cars;
import racingcar.view.InputView;

public class Controller {
    public void run(){
        String input = InputView.requestCarNames();
        Cars cars = Cars.create(input);

        String roundCount = InputView.requestRoundCount();
    }

}
