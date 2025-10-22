package racingcar.Controller;

import racingcar.View.InputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {

    private final InputView inputView = new InputView();

    public void race(){

        List<String> nameOfCars = new ArrayList<>();
        int numberOfExecution = 0;

        nameOfCars = inputView.getNameOfCars();
        numberOfExecution = inputView.getNumberOfExecution();

    }

}
