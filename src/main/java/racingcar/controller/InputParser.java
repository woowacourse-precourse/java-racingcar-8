package racingcar.controller;

import java.util.List;
import racingcar.model.Car;

public class InputParser {

    public static List<String> parseCarNames(String carNamesInput) {
        return List.of(carNamesInput.split(","));
    }
}
