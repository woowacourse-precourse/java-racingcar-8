package racingcar.utils;

import java.util.List;

public class Parser {
    public List<String> splitCarNames(String carNames, String delimiter) {
        return List.of(carNames.split(delimiter));
    }
}
