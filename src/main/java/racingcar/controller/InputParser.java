package racingcar.controller;

import java.util.List;

public class InputParser {

    public static List<String> parseCarNames(String carNamesInput) {
        return List.of(carNamesInput.split(","));
    }
}
