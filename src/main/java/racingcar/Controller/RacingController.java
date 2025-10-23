package racingcar.Controller;

import racingcar.Model.Cars;
import racingcar.View.InputView;
import racingcar.View.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {

    private final OutputView outputView = new OutputView();

    private Cars cars = new Cars();

    public void race(){

        cars.introduce();

        outputView.printResult();

    }

}
