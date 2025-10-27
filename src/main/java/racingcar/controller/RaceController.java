package racingcar.controller;

import java.util.List;
import java.util.Arrays;
import racingcar.model.Cars;
import racingcar.view.Input;
import racingcar.view.Output;
import racingcar.util.Parser;
import racingcar.util.NumberGenerator;
import racingcar.model.Car;

public class RaceController {
    private final Input inputView;
//    private final Output ouputView;

    public RaceController() {
        this.inputView = new Input();
//        this.outputView = new Output();
    }

    public void run() {
        // input
        String rawInputName = inputView.readCarNames();
        List<String> names = Parser.parseInput(rawInputName);

        String rawInputTryNum = inputView.readTryNums();
        int tryNumber = Integer.parseInt(rawInputTryNum);

        // cars
        Cars cars = Cars.formNames(names);
        for (int i = 0; i < tryNumber; i++) {
            cars.runRound(NumberGenerator.getRandomNumber());
        }
    }
}
