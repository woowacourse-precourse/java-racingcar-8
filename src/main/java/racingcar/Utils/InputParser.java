package racingcar.Utils;

import java.util.List;

public class InputParser {
    public List<String> parseCarNames(String input) {
        return List.of(input.split(","));
    }

    public Integer parseStepCount(String input) {
        return Integer.parseInt(input);
    }
}
